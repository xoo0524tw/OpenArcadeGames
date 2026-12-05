package ro.fr33styler.arcade.game.splegg;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.splegg.command.SpleggCreateCommand;
import ro.fr33styler.arcade.game.splegg.config.SpleggConfiguration;
import ro.fr33styler.arcade.game.splegg.config.SpleggSettings;
import ro.fr33styler.arcade.game.splegg.config.message.SpleggMessages;
import ro.fr33styler.arcade.game.splegg.listener.SpleggListener;
import ro.fr33styler.arcade.game.splegg.session.SpleggSessions;
import ro.fr33styler.arcade.game.splegg.statistics.SpleggStatistics;
import ro.fr33styler.arcade.game.splegg.storage.SpleggStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class SpleggManager extends AbstractGameManager {
   private final Command command;
   private final SpleggStorage storage;
   private final SpleggMessages messages = new SpleggMessages();
   private final Map<UUID, SpleggStatistics> playerStatistics = new HashMap<>();
   private final SpleggConfiguration configuration = new SpleggConfiguration();
   private final SpleggListener listener = new SpleggListener(this);
   private final Map<String, SpleggConfiguration> perGameConfigurations = new HashMap<>();
   private final SpleggSessions sessions = new SpleggSessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.of(
      "wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses, "blocks_hit", this.messages::getStatisticBlocksHit, "eggs_fired", this.messages::getStatisticEggsFired
   );

   public SpleggManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "splegg", "Splegg");
      this.storage = new SpleggStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "splegg", new String[]{"spg"});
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

   public SpleggStorage getStorage() {
      return this.storage;
   }

   public SpleggSessions getSessions() {
      return this.sessions;
   }

   public SpleggConfiguration getConfiguration() {
      return this.configuration;
   }

   public SpleggSettings getSettings() {
      return this.configuration.getSettings();
   }

   public SpleggMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      SpleggStatistics spleggStatistics = new SpleggStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(spleggStatistics);
      this.playerStatistics.put(player.getUniqueId(), spleggStatistics);
   }

   public SpleggStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, SpleggConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new SpleggCreateCommand(this));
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
      return new StoredLeaderboard(this, gameLeaderboardSettings, "splegg");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      SpleggConfiguration spleggConfiguration = new SpleggConfiguration();
      spleggConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            SpleggConfiguration spleggConfiguration2 = new SpleggConfiguration();
            spleggConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), spleggConfiguration2);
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
