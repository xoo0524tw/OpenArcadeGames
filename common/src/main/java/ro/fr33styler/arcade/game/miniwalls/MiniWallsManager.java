package ro.fr33styler.arcade.game.miniwalls;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.command.RejoinGameCommand;
import ro.fr33styler.arcade.engine.game.ui.GameMenuPage;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.miniwalls.command.MiniWallsCreateCommand;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsConfiguration;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsSettings;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKits;
import ro.fr33styler.arcade.game.miniwalls.listener.MiniWallsListener;
import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.game.miniwalls.session.MiniWallsSessions;
import ro.fr33styler.arcade.game.miniwalls.statistics.MiniWallsStatistics;
import ro.fr33styler.arcade.game.miniwalls.storage.MiniWallsStorage;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.api.engine.util.Path;

public class MiniWallsManager extends AbstractGameManager {
   private MiniWallsEntityFactory miniWallsEntityFactory;
   private final Command command;
   private final MiniWallsStorage storage;
   private final MiniWallsMessages messages = new MiniWallsMessages();
   private final Map<UUID, MiniWallsStatistics> playerStatistics = new HashMap<>();
   private final MiniWallsConfiguration configuration = new MiniWallsConfiguration();
   private final MiniWallsListener listener = new MiniWallsListener(this);
   private final Map<String, MiniWallsConfiguration> perGameConfigurations = new HashMap<>();
   private final MiniWallsSessions sessions = new MiniWallsSessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.ofEntries(
      Map.entry("wins", this.messages::getStatisticWins),
      Map.entry("win_streak", this.messages::getStatisticWinStreak),
      Map.entry("current_win_streak", this.messages::getStatisticCurrentWinStreak),
      Map.entry("loses", this.messages::getStatisticLoses),
      Map.entry("kills", this.messages::getStatisticKills),
      Map.entry("kills_final", this.messages::getStatisticKillsFinal),
      Map.entry("deaths", this.messages::getStatisticDeaths),
      Map.entry("arrows_hit", this.messages::getStatisticArrowsHit),
      Map.entry("arrows_shot", this.messages::getStatisticArrowsShot),
      Map.entry("wither_kills", this.messages::getStatisticWitherKills),
      Map.entry("wither_damage", this.messages::getStatisticWitherDamage)
   );

   public MiniWallsManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "mini-walls", "Mini Walls");
      this.storage = new MiniWallsStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "miniwalls", new String[]{"mw"});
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

   public MiniWallsEntityFactory getMiniWallsEntityFactory() {
      return this.miniWallsEntityFactory;
   }

   public MiniWallsStorage getStorage() {
      return this.storage;
   }

   public MiniWallsSessions getSessions() {
      return this.sessions;
   }

   public MiniWallsConfiguration getConfiguration() {
      return this.configuration;
   }

   public MiniWallsSettings getSettings() {
      return this.configuration.getSettings();
   }

   public MiniWallsMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      MiniWallsStatistics miniWallsStatistics = new MiniWallsStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(miniWallsStatistics);
      this.playerStatistics.put(player.getUniqueId(), miniWallsStatistics);
   }

   public MiniWallsStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, MiniWallsConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   public void recordFinalStatistics(UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      MiniWallsStatistics miniWallsStatistics = this.getData(uuid);
      if (miniWallsStatistics != null && miniWallsStatistics.isLoaded()) {
         miniWallsStatistics.recordMatchStats(miniWallsTeamMember);
         this.storage.getStatisticsRepository().saveStatistics(miniWallsStatistics);
      } else {
         this.storage.getStatisticsRepository().savePeriodicStatistics(uuid, miniWallsTeamMember);
      }

      this.storage.getStatisticsRepository().savePeriodicMatchStats(uuid, miniWallsTeamMember);
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new MiniWallsCreateCommand(this));
      this.command.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
      this.command.putExecutor(Path.of("rejoin"), new RejoinGameCommand(this));
   }

   @Override
   protected void initDefaultProperties() {
      super.initDefaultProperties();
      this.defaultProperties.put("kit", MiniWallsKits.kit.getId());
   }

   @Override
   protected void populateMenu(GameMenuPage gameMenuPage, Context context) {
      super.populateMenu(gameMenuPage, context);
      gameMenuPage.page().setSlot(35, defaultUser -> {
         defaultUser.toPlayer().closeInventory();
         this.getSessions().rejoin(defaultUser);
      }, new ItemBuilder(Material.ENDER_PEARL).setDisplayName(this.getMessages().getJoinGuiRejoinName()).setLore(this.getMessages().getJoinGuiRejoinLore()).build());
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
      return new StoredLeaderboard(this, gameLeaderboardSettings, "mini_walls");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      MiniWallsConfiguration miniWallsConfiguration = new MiniWallsConfiguration();
      miniWallsConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            MiniWallsConfiguration miniWallsConfiguration2 = new MiniWallsConfiguration();
            miniWallsConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), miniWallsConfiguration2);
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
      this.miniWallsEntityFactory = VersionAdapters.get().createMiniWallsEntityFactorySelector().select();
      this.storage.getStatisticsRepository().createTables();
      super.start();
      this.getEngine().getAddonManager().registerListener(this.listener);
   }

   @Override
   public void stop() {
      super.stop();
      this.getEngine().getAddonManager().unregisterListener(this.listener);
   }
}
