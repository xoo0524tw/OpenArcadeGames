package ro.fr33styler.arcade.game.quake;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.quake.command.QuakeCreateCommand;
import ro.fr33styler.arcade.game.quake.config.QuakeConfiguration;
import ro.fr33styler.arcade.game.quake.config.QuakeSettings;
import ro.fr33styler.arcade.game.quake.config.message.QuakeMessages;
import ro.fr33styler.arcade.game.quake.listener.QuakeListener;
import ro.fr33styler.arcade.game.quake.session.QuakeSessions;
import ro.fr33styler.arcade.game.quake.statistics.QuakeStatistics;
import ro.fr33styler.arcade.game.quake.storage.QuakeStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class QuakeManager extends AbstractGameManager {
   private final Command command;
   private final QuakeStorage storage;
   private final QuakeMessages messages = new QuakeMessages();
   private final Map<UUID, QuakeStatistics> f = new HashMap<>();
   private final QuakeConfiguration configuration = new QuakeConfiguration();
   private final QuakeListener listener = new QuakeListener(this);
   private final Map<String, QuakeConfiguration> i = new HashMap<>();
   private final QuakeSessions sessions = new QuakeSessions(this);
   private final Map<String, Supplier<String>> k = Map.of(
      "wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses, "kills", this.messages::getStatisticKills, "deaths", this.messages::getStatisticDeaths
   );

   public QuakeManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "quake", "Quake");
      this.storage = new QuakeStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "quake", new String[]{"qk"});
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

   public QuakeStorage getStorage() {
      return this.storage;
   }

   public QuakeSessions getSessions() {
      return this.sessions;
   }

   public QuakeConfiguration getConfiguration5() {
      return this.configuration;
   }

   public QuakeSettings getSettings() {
      return this.configuration.getSettings();
   }

   public QuakeMessages getMessages() {
      return this.messages;
   }

   @Override
   public void loadPlayerData(Player player) {
      QuakeStatistics quakeStatistics = new QuakeStatistics(this, player.getUniqueId(), player.getName());
      this.storage.e().a(quakeStatistics);
      this.f.put(player.getUniqueId(), quakeStatistics);
   }

   public QuakeStatistics getData(UUID uuid) {
      return this.f.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.f.remove(uuid);
   }

   public Map<String, QuakeConfiguration> G() {
      return this.i;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new QuakeCreateCommand(this));
      this.command.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardTitles() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardSources() {
      return this.k;
   }

   @Override
   public LeaderboardSource createLeaderboardSource(GameLeaderboardSettings gameLeaderboardSettings) {
      return new StoredLeaderboard(this, gameLeaderboardSettings, "quake");
   }

   private void H() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      QuakeConfiguration quakeConfiguration = new QuakeConfiguration();
      quakeConfiguration.a(this.getConfigManager(), new File(file, "id_1"));
      this.i.put("id_1", this.configuration);
      Files.a(file, file2 -> {
         if (file2.isDirectory()) {
            QuakeConfiguration quakeConfiguration2 = new QuakeConfiguration();
            quakeConfiguration2.a(this.getConfigManager(), file2);
            this.i.put(file2.getName(), quakeConfiguration2);
         }
      });
   }

   @Override
   protected void reloadConfig() {
      super.reloadConfig();
      this.configuration.a(this.getEngine().getConfigManager(), this.getDataFolder());
      this.H();
   }

   @Override
   public void start() {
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
