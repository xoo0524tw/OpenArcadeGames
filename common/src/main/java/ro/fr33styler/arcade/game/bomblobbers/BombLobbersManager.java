package ro.fr33styler.arcade.game.bomblobbers;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.bomblobbers.command.BombLobbersCreateCommand;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersConfiguration;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.listener.BombLobbersListener;
import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.game.bomblobbers.session.BombLobbersSessions;
import ro.fr33styler.arcade.game.bomblobbers.statistics.BombLobbersStatistics;
import ro.fr33styler.arcade.game.bomblobbers.storage.BombLobbersStorage;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class BombLobbersManager extends AbstractGameManager {
   private BombLobbersTntFactory bombLobbersTntFactory;
   private final Command command;
   private final BombLobbersStorage storage;
   private final BombLobbersMessages messages = new BombLobbersMessages();
   private final Map<UUID, BombLobbersStatistics> playerStatistics = new HashMap<>();
   private final BombLobbersConfiguration configuration = new BombLobbersConfiguration();
   private final BombLobbersListener listener = new BombLobbersListener(this);
   private final Map<String, BombLobbersConfiguration> perGameConfigurations = new HashMap<>();
   private final BombLobbersSessions sessions = new BombLobbersSessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.of(
      "wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses, "kills", this.messages::getStatisticKills
   );

   public BombLobbersManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "bomb-lobbers", "Bomb Lobbers");
      this.storage = new BombLobbersStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "bomblobbers", new String[]{"bl"});
      this.registerCommands();
   }

   @Override
   public String getVersion() {
      return "2.0";
   }

   public BombLobbersTntFactory getTntFactory() {
      return this.bombLobbersTntFactory;
   }

   @Override
   public Command getCommand() {
      return this.command;
   }

   public BombLobbersStorage getStorage() {
      return this.storage;
   }

   public BombLobbersSessions getSessions() {
      return this.sessions;
   }

   public BombLobbersConfiguration getConfiguration() {
      return this.configuration;
   }

   public BombLobbersSettings getSettings() {
      return this.configuration.getSettings();
   }

   public BombLobbersMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      BombLobbersStatistics bombLobbersStatistics = new BombLobbersStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(bombLobbersStatistics);
      this.playerStatistics.put(player.getUniqueId(), bombLobbersStatistics);
   }

   public BombLobbersStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, BombLobbersConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new BombLobbersCreateCommand(this));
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
      return new StoredLeaderboard(this, gameLeaderboardSettings, "bomb_lobbers");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      BombLobbersConfiguration bombLobbersConfiguration = new BombLobbersConfiguration();
      bombLobbersConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            BombLobbersConfiguration bombLobbersConfiguration2 = new BombLobbersConfiguration();
            bombLobbersConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), bombLobbersConfiguration2);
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
      this.bombLobbersTntFactory = VersionAdapters.get().createBombLobbersTntFactorySelector().select();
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
