package ro.fr33styler.arcade.game.prophunt;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.prophunt.command.PropHuntCreateCommand;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntConfiguration;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntSettings;
import ro.fr33styler.arcade.game.prophunt.config.message.PropHuntMessages;
import ro.fr33styler.arcade.game.prophunt.listener.PropHuntListener;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.game.prophunt.session.PropHuntSessions;
import ro.fr33styler.arcade.game.prophunt.statistics.PropHuntStatistics;
import ro.fr33styler.arcade.game.prophunt.storage.PropHuntStorage;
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

public class PropHuntManager extends AbstractGameManager {
   private PropHuntPropFactory propHuntPropFactory;
   private final Command command;
   private final PropHuntStorage storage;
   private final PropHuntMessages messages = new PropHuntMessages();
   private final Map<UUID, PropHuntStatistics> h = new HashMap<>();
   private final PropHuntConfiguration configuration = new PropHuntConfiguration();
   private final PropHuntListener listener = new PropHuntListener(this);
   private final Map<String, PropHuntConfiguration> k = new HashMap<>();
   private final PropHuntSessions sessions = new PropHuntSessions(this);
   private final Map<String, Supplier<String>> m = Map.of(
      "wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses, "hider_wins", this.messages::getStatisticHiderWins, "seeker_wins", this.messages::getStatisticSeekerWins
   );

   public PropHuntManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "prop-hunt", "Prop Hunt");
      this.storage = new PropHuntStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "prophunt", new String[]{"ph"});
      this.registerCommands();
   }

   @Override
   public String getVersion() {
      return "2.0";
   }

   public PropHuntPropFactory getPropHuntPropFactory() {
      return this.propHuntPropFactory;
   }

   @Override
   public Command getCommand() {
      return this.command;
   }

   public PropHuntStorage getStorage() {
      return this.storage;
   }

   public PropHuntSessions getSessions() {
      return this.sessions;
   }

   public PropHuntConfiguration getConfiguration4() {
      return this.configuration;
   }

   public PropHuntSettings getSettings() {
      return this.configuration.getSettings();
   }

   public PropHuntMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      PropHuntStatistics propHuntStatistics = new PropHuntStatistics(this, player.getUniqueId(), player.getName());
      this.storage.e().a(propHuntStatistics);
      this.h.put(player.getUniqueId(), propHuntStatistics);
   }

   public PropHuntStatistics getData(UUID uuid) {
      return this.h.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.h.remove(uuid);
   }

   public Map<String, PropHuntConfiguration> H() {
      return this.k;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new PropHuntCreateCommand(this));
      this.command.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardTitles() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardSources() {
      return this.m;
   }

   @Override
   public LeaderboardSource createLeaderboardSource(GameLeaderboardSettings gameLeaderboardSettings) {
      return new StoredLeaderboard(this, gameLeaderboardSettings, "prop_hunt");
   }

   private void I() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      PropHuntConfiguration propHuntConfiguration = new PropHuntConfiguration();
      propHuntConfiguration.a(this.getConfigManager(), new File(file, "id_1"));
      this.k.put("id_1", this.configuration);
      Files.a(file, file2 -> {
         if (file2.isDirectory()) {
            PropHuntConfiguration propHuntConfiguration2 = new PropHuntConfiguration();
            propHuntConfiguration2.a(this.getConfigManager(), file2);
            this.k.put(file2.getName(), propHuntConfiguration2);
         }
      });
   }

   @Override
   protected void reloadConfig() {
      super.reloadConfig();
      this.configuration.a(this.getEngine().getConfigManager(), this.getDataFolder());
      this.I();
   }

   @Override
   public void start() {
      this.propHuntPropFactory = VersionAdapters.get().createPropHuntPropFactorySelector().select();
      this.storage.e().b();
      super.start();
      this.getMenuPage().page().a(35, null, null);
      this.getEngine().getAddonManager().registerListener(this.listener);
   }

   @Override
   public void stop() {
      super.stop();
      this.getEngine().getAddonManager().unregisterListener(this.listener);
   }
}
