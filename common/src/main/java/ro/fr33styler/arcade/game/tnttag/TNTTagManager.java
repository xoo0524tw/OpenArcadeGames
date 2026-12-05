package ro.fr33styler.arcade.game.tnttag;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.tnttag.command.TNTTagCreateCommand;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagConfiguration;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings;
import ro.fr33styler.arcade.game.tnttag.config.message.TNTTagMessages;
import ro.fr33styler.arcade.game.tnttag.listener.TNTTagListener;
import ro.fr33styler.arcade.game.tnttag.session.TNTTagSessions;
import ro.fr33styler.arcade.game.tnttag.statistics.TNTTagStatistics;
import ro.fr33styler.arcade.game.tnttag.storage.TNTTagStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class TNTTagManager extends AbstractGameManager {
   private final Command command;
   private final TNTTagStorage storage;
   private final TNTTagMessages messages = new TNTTagMessages();
   private final Map<UUID, TNTTagStatistics> playerStatistics = new HashMap<>();
   private final TNTTagConfiguration configuration = new TNTTagConfiguration();
   private final TNTTagListener listener = new TNTTagListener(this);
   private final Map<String, TNTTagConfiguration> perGameConfigurations = new HashMap<>();
   private final TNTTagSessions sessions = new TNTTagSessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.of(
      "wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses, "kills", this.messages::getStatisticKills, "deaths", this.messages::getStatisticDeaths
   );

   public TNTTagManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "tnt-tag", "TNT Tag");
      this.storage = new TNTTagStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "tnttag", new String[]{"tg"});
      this.registerCommands();
   }

   @Override
   public String getVersion() {
      return "2.0";
   }

   @Override
   public Command getCommand() {
      return this.command;
   }

   public TNTTagStorage getStorage() {
      return this.storage;
   }

   public TNTTagSessions getSessions() {
      return this.sessions;
   }

   public TNTTagConfiguration getConfiguration() {
      return this.configuration;
   }

   public TNTTagSettings getSettings() {
      return this.configuration.getSettings();
   }

   public TNTTagMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      TNTTagStatistics tNTTagStatistics = new TNTTagStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(tNTTagStatistics);
      this.playerStatistics.put(player.getUniqueId(), tNTTagStatistics);
   }

   public TNTTagStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, TNTTagConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new TNTTagCreateCommand(this));
      this.command.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardTitles() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardSources() {
      return this.leaderboardSources;
   }

   @Override
   public LeaderboardSource createLeaderboardSource(GameLeaderboardSettings gameLeaderboardSettings) {
      return new StoredLeaderboard(this, gameLeaderboardSettings, "tnt_tag");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      TNTTagConfiguration tNTTagConfiguration = new TNTTagConfiguration();
      tNTTagConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            TNTTagConfiguration tNTTagConfiguration2 = new TNTTagConfiguration();
            tNTTagConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), tNTTagConfiguration2);
         }
      });
   }

   @Override
   protected void reloadConfig() {
      super.reloadConfig();
      this.configuration.load(this.getEngine().getConfigManager(), this.getDataFolder());
      this.loadPerGameConfigurations();
   }

   @Override
   public void start() {
      this.storage.getStatisticsRepository().createTables();
      super.start();
      this.getMenuPage().page().setSlot(35, null, null);
      this.getEngine().getAddonManager().registerListener(this.listener);
   }

   @Override
   public void stop() {
      super.stop();
      this.getEngine().getAddonManager().unregisterListener(this.listener);
   }
}
