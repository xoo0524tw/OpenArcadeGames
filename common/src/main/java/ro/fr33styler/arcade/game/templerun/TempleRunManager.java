package ro.fr33styler.arcade.game.templerun;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.templerun.command.TempleRunCreateCommand;
import ro.fr33styler.arcade.game.templerun.config.TempleRunConfiguration;
import ro.fr33styler.arcade.game.templerun.config.TempleRunSettings;
import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;
import ro.fr33styler.arcade.game.templerun.listener.TempleRunListener;
import ro.fr33styler.arcade.game.templerun.session.TempleRunSessions;
import ro.fr33styler.arcade.game.templerun.statistics.TempleRunStatistics;
import ro.fr33styler.arcade.game.templerun.storage.TempleRunStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class TempleRunManager extends AbstractGameManager {
   private final Command command;
   private final TempleRunStorage storage;
   private final TempleRunMessages messages = new TempleRunMessages();
   private final Map<UUID, TempleRunStatistics> playerStatistics = new HashMap<>();
   private final TempleRunConfiguration configuration = new TempleRunConfiguration();
   private final TempleRunListener listener = new TempleRunListener(this);
   private final Map<String, TempleRunConfiguration> perGameConfigurations = new HashMap<>();
   private final TempleRunSessions sessions = new TempleRunSessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.of(
      "wins",
      this.messages::getStatisticWins,
      "win_streak",
      this.messages::getStatisticWinStreak,
      "current_win_streak",
      this.messages::getStatisticCurrentWinStreak,
      "loses",
      this.messages::getStatisticLoses,
      "attempts",
      this.messages::getStatisticAttempts,
      "coins_collected",
      this.messages::getStatisticCoinsCollecteed
   );

   public TempleRunManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "temple-run", "Temple Run");
      this.storage = new TempleRunStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "templerun", new String[]{"trun"});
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

   public TempleRunStorage getStorage() {
      return this.storage;
   }

   public TempleRunSessions getSessions() {
      return this.sessions;
   }

   public TempleRunConfiguration getConfiguration() {
      return this.configuration;
   }

   public TempleRunSettings getSettings() {
      return this.configuration.getSettings();
   }

   public TempleRunMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      TempleRunStatistics templeRunStatistics = new TempleRunStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(templeRunStatistics);
      this.playerStatistics.put(player.getUniqueId(), templeRunStatistics);
   }

   public TempleRunStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, TempleRunConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new TempleRunCreateCommand(this));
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
      return new StoredLeaderboard(this, gameLeaderboardSettings, "temple_run");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      TempleRunConfiguration templeRunConfiguration = new TempleRunConfiguration();
      templeRunConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            TempleRunConfiguration templeRunConfiguration2 = new TempleRunConfiguration();
            templeRunConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), templeRunConfiguration2);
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
      this.configuration.load(this.getEngine().getConfigManager(), this.getDataFolder());
      this.getConfigManager().tryLoad(this.messages, new File(this.getDataFolder(), "messages.yml"));
      this.loadPerGameConfigurations();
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
