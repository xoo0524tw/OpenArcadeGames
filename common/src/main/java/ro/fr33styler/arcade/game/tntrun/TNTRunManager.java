package ro.fr33styler.arcade.game.tntrun;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.tntrun.command.TNTRunCreateCommand;
import ro.fr33styler.arcade.game.tntrun.config.TNTRunConfiguration;
import ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings;
import ro.fr33styler.arcade.game.tntrun.config.message.TNTRunMessages;
import ro.fr33styler.arcade.game.tntrun.listener.TNTRunListener;
import ro.fr33styler.arcade.game.tntrun.session.TNTRunSessions;
import ro.fr33styler.arcade.game.tntrun.statistics.TNTRunStatistics;
import ro.fr33styler.arcade.game.tntrun.storage.TNTRunStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class TNTRunManager extends AbstractGameManager {
   private final Command command;
   private final TNTRunStorage storage;
   private final TNTRunMessages messages = new TNTRunMessages();
   private final Map<UUID, TNTRunStatistics> playerStatistics = new HashMap<>();
   private final TNTRunConfiguration configuration = new TNTRunConfiguration();
   private final TNTRunListener listener = new TNTRunListener(this);
   private final Map<String, TNTRunConfiguration> perGameConfigurations = new HashMap<>();
   private final TNTRunSessions sessions = new TNTRunSessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.of("wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses);

   public TNTRunManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "tnt-run", "TNT Run");
      this.storage = new TNTRunStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "tntrun", new String[]{"tr"});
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

   public TNTRunStorage getStorage() {
      return this.storage;
   }

   public TNTRunSessions getSessions() {
      return this.sessions;
   }

   public TNTRunConfiguration getConfiguration() {
      return this.configuration;
   }

   public TNTRunSettings getSettings() {
      return this.configuration.getSettings();
   }

   public TNTRunMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      TNTRunStatistics tNTRunStatistics = new TNTRunStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(tNTRunStatistics);
      this.playerStatistics.put(player.getUniqueId(), tNTRunStatistics);
   }

   public TNTRunStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, TNTRunConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new TNTRunCreateCommand(this));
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
      return new StoredLeaderboard(this, gameLeaderboardSettings, "tnt_run");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      TNTRunConfiguration tNTRunConfiguration = new TNTRunConfiguration();
      tNTRunConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            TNTRunConfiguration tNTRunConfiguration2 = new TNTRunConfiguration();
            tNTRunConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), tNTRunConfiguration2);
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
