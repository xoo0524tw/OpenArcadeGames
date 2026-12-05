package ro.fr33styler.arcade.game.partygames;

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
import ro.fr33styler.arcade.game.partygames.command.PartyGamesCreateCommand;
import ro.fr33styler.arcade.game.partygames.command.round.AddPartyRoundCommand;
import ro.fr33styler.arcade.game.partygames.command.round.RemovePartyRoundCommand;
import ro.fr33styler.arcade.game.partygames.command.round.SkipPartyRoundCommand;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesConfiguration;
import ro.fr33styler.arcade.game.partygames.config.PartyGamesSettings;
import ro.fr33styler.arcade.game.partygames.config.message.PartyGamesMessages;
import ro.fr33styler.arcade.game.partygames.listener.PartyGamesListener;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesFallingBlockFactory;
import ro.fr33styler.arcade.game.partygames.session.PartyGamesSessions;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.storage.PartyGamesStorage;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;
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

public class PartyGamesManager extends AbstractGameManager {
   private PartyGamesFallingBlockFactory fallingBlockFactory;
   private final Command command;
   private final PartyGamesStorage storage;
   private final PartyGamesMessages messages = new PartyGamesMessages();
   private final Map<UUID, PartyGamesStatistics> playerStats = new HashMap<>();
   private final PartyGamesConfiguration defaultConfiguration = new PartyGamesConfiguration();
   private final PartyGamesListener listener = new PartyGamesListener(this);
   private final Map<String, PartyGamesConfiguration> configurations = new HashMap<>();
   private final PartyGamesSessions sessions = new PartyGamesSessions(this);
   private final Map<String, Supplier<String>> leaderboardTitles = Map.of("wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses);

   public PartyGamesManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "party-games", "Party Games");
      this.storage = new PartyGamesStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "partygames", new String[]{"pg"});
      this.registerCommands();
   }

   @Override
   public String getVersion() {
      return "2.0";
   }

   public PartyGamesFallingBlockFactory getFallingBlockFactory() {
      return this.fallingBlockFactory;
   }

   @Override
   public Command getCommand() {
      return this.command;
   }

   public PartyGamesStorage getStorage() {
      return this.storage;
   }

   public PartyGamesSessions getSessions() {
      return this.sessions;
   }

   public PartyGamesConfiguration getDefaultConfiguration() {
      return this.defaultConfiguration;
   }

   public PartyGamesSettings getSettings() {
      return this.defaultConfiguration.getSettings();
   }

   public PartyGamesMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      PartyGamesStatistics partyGamesStatistics = new PartyGamesStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(partyGamesStatistics);
      this.playerStats.put(player.getUniqueId(), partyGamesStatistics);
   }

   public PartyGamesStatistics getData(UUID uuid) {
      return this.playerStats.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStats.remove(uuid);
   }

   public Map<String, PartyGamesConfiguration> getConfigurations() {
      return this.configurations;
   }

   public void updateTeamStats(UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      PartyGamesStatistics partyGamesStatistics = this.getData(uuid);
      if (partyGamesStatistics != null && partyGamesStatistics.isLoaded()) {
         partyGamesStatistics.recordMatchStats(partyGamesTeamMember);
         this.storage.getStatisticsRepository().saveStatistics(partyGamesStatistics);
      } else {
         this.storage.getStatisticsRepository().saveAllTimeMatchStats(uuid, partyGamesTeamMember);
      }

      this.storage.getStatisticsRepository().savePeriodicMatchStats(uuid, partyGamesTeamMember);
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new PartyGamesCreateCommand(this));
      this.command.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
      this.command.putExecutor(Path.of("rejoin"), new RejoinGameCommand(this));
      this.command.putExecutor(Path.of("skip"), new SkipPartyRoundCommand(this));
      this.command.putExecutor(Path.of("add"), new AddPartyRoundCommand(this));
      this.command.putExecutor(Path.of("remove"), new RemovePartyRoundCommand(this));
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
      return this.leaderboardTitles;
   }

   @Override
   public LeaderboardSource createLeaderboardSource(GameLeaderboardSettings gameLeaderboardSettings) {
      return new StoredLeaderboard(this, gameLeaderboardSettings, "party_games");
   }

   private void loadArenaConfigs() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      PartyGamesConfiguration partyGamesConfiguration = new PartyGamesConfiguration();
      partyGamesConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.configurations.put("id_1", this.defaultConfiguration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            PartyGamesConfiguration partyGamesConfiguration2 = new PartyGamesConfiguration();
            partyGamesConfiguration2.load(this.getConfigManager(), file2);
            this.configurations.put(file2.getName(), partyGamesConfiguration2);
         }
      });
   }

   @Override
   protected void reloadConfig() {
      super.reloadConfig();
      this.defaultConfiguration.load(this.getEngine().getConfigManager(), this.getDataFolder());
      this.loadArenaConfigs();
   }

   @Override
   public void start() {
      this.fallingBlockFactory = VersionAdapters.get().createPartyGamesFallingBlockFactorySelector().select();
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
