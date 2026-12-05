package ro.fr33styler.arcade;

import java.util.HashMap;
import org.bukkit.plugin.java.JavaPlugin;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;
import ro.fr33styler.arcade.api.engine.util.Path;
import ro.fr33styler.arcade.engine.addon.command.AddonRepositoryAllCommand;
import ro.fr33styler.arcade.engine.addon.command.AddonRepositoryPageCommand;
import ro.fr33styler.arcade.engine.addon.command.InstallAddonCommand;
import ro.fr33styler.arcade.engine.addon.command.ListAddonsCommand;
import ro.fr33styler.arcade.engine.addon.command.ManageAddonCommand;
import ro.fr33styler.arcade.engine.addon.command.RefreshAddonRepositoryCommand;
import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.command.admin.ReloadEngineCommand;
import ro.fr33styler.arcade.engine.command.admin.SetLobbyCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.command.AddLeaderboardCommand;
import ro.fr33styler.arcade.engine.leaderboard.command.AddLeaderboardToggleCommand;
import ro.fr33styler.arcade.engine.leaderboard.command.RemoveLeaderboardCommand;
import ro.fr33styler.arcade.engine.leaderboard.command.RemoveLeaderboardToggleCommand;
import ro.fr33styler.arcade.engine.network.autojoin.command.AddRemoteJoinCommand;
import ro.fr33styler.arcade.engine.network.autojoin.command.QuickJoinCommand;
import ro.fr33styler.arcade.engine.network.autojoin.command.RemoveRemoteJoinCommand;
import ro.fr33styler.arcade.engine.spectator.command.SpectatePlayerCommand;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.VersionAdapter;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.platform.version.VersionSelector;
import ro.fr33styler.arcade.vendor.bstats.BukkitMetrics;
import ro.fr33styler.arcade.vendor.bstats.chart.AdvancedPieChart;
import ro.fr33styler.arcade.vendor.bstats.chart.SingleLineChart;

public abstract class ArcadeGames extends JavaPlugin {
   private Command command;
   private DefaultEngine engine;
   private final BukkitMetrics bukkitMetrics = new BukkitMetrics(this, 19478);

   protected abstract VersionAdapter createVersionAdapter();

   @Override
   public void onEnable() {
      VersionAdapters.set(this.createVersionAdapter());
      VersionSelector<ServerPlatform> versionSelector = VersionSelector.createPlatformSelector();
      BasicLogger basicLogger = new BasicLogger(this.getName());
      ServerPlatform serverPlatform = versionSelector.select();
      if (serverPlatform != null) {
         basicLogger.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         basicLogger.sendInfo(this.getName() + " plugin is loading... ");
         basicLogger.sendInfo(" Author: Fr33styler");
         basicLogger.sendInfo(" Version: " + this.getDescription().getVersion());
         basicLogger.sendInfo(" - Loading engine...");
         this.engine = new DefaultEngine("arcade", this, this.getDataFolder(), serverPlatform);
         this.command = new DefaultCommand(this.engine, "Arcade", "arcade", new String[]{"arc"});
         this.registerCommands();
         VersionAdapters.get().registerCommand(this, serverPlatform, this.command, this.engine.getSettings().isUseBrigadierCommands());
         this.engine.getGameManagerRegistry().register(new BlockPartyManager(this.engine));
         this.engine.getGameManagerRegistry().register(new BombLobbersManager(this.engine));
         this.engine.getGameManagerRegistry().register(new MiniWallsManager(this.engine));
         this.engine.getGameManagerRegistry().register(new PartyGamesManager(this.engine));
         this.engine.getGameManagerRegistry().register(new PropHuntManager(this.engine));
         this.engine.getGameManagerRegistry().register(new QuakeManager(this.engine));
         this.engine.getGameManagerRegistry().register(new SpleggManager(this.engine));
         this.engine.getGameManagerRegistry().register(new TempleRunManager(this.engine));
         this.engine.getGameManagerRegistry().register(new TNTTagManager(this.engine));
         this.engine.getGameManagerRegistry().register(new TNTRunManager(this.engine));
         this.engine.start();
         this.registerMetricsCharts(this.engine);
         basicLogger.sendInfo(this.getName() + " has been loaded!");
         basicLogger.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
      } else {
         basicLogger.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         basicLogger.sendInfo(this.getName() + " only works for: ");

         for (String versionLabel : versionSelector.getSupportedVersions()) {
            basicLogger.sendInfo(" - " + versionLabel);
         }

         basicLogger.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         super.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      if (this.engine != null) {
         BasicLogger basicLogger = this.getEngine().getLogger();
         basicLogger.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         basicLogger.sendInfo(this.getName() + " plugin is unloading... ");
         this.engine.stop();
         if (this.command != null) {
            VersionAdapters.get().unregisterCommand(this.engine.getPlatform(), this.command, this.engine.getSettings().isUseBrigadierCommands());
         }

         basicLogger.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
      }
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   private void registerCommands() {
      this.command.putExecutor(Path.of("leaderboard", "add"), new AddLeaderboardCommand(this.engine));
      this.command.putExecutor(Path.of("leaderboard", "addToggler"), new AddLeaderboardToggleCommand(this.engine));
      this.command.putExecutor(Path.of("leaderboard", "removeToggler"), new RemoveLeaderboardToggleCommand(this.engine));
      this.command.putExecutor(Path.of("leaderboard", "remove"), new RemoveLeaderboardCommand(this.engine));
      this.command.putExecutor(Path.of("addon", "list"), new ListAddonsCommand(this.engine.getAddonManager()));
      this.command.putExecutor(Path.of("addon", "delete"), new ManageAddonCommand(this.engine.getAddonManager()));
      this.command.putExecutor(Path.of("addon", "repository", "download"), new InstallAddonCommand(this.engine.getAddonManager()));
      this.command.putExecutor(Path.of("addon", "repository", "refresh"), new RefreshAddonRepositoryCommand(this.engine.getAddonManager()));
      this.command.putExecutor(Path.of("addon", "repository", "list"), new AddonRepositoryAllCommand(this.engine.getAddonManager()));
      this.command.putExecutor(Path.of("addon", "repository", "list"), new AddonRepositoryPageCommand(this.engine.getAddonManager()));
      this.command.putExecutor(Path.of("autojoin", "addHub"), new AddRemoteJoinCommand(this.engine));
      this.command.putExecutor(Path.of("autojoin", "removeHub"), new RemoveRemoteJoinCommand(this.engine));
      this.command.putExecutor(Path.of("autojoin", "addHub"), new AddRemoteJoinCommand(this.engine));
      this.command.putExecutor(Path.of("autojoin", "removeHub"), new RemoveRemoteJoinCommand(this.engine));
      this.command.putExecutor(Path.of("reload"), new ReloadEngineCommand(this.engine));
      this.command.putExecutor(Path.of("quickjoin"), new QuickJoinCommand(this.engine));
      this.command.putExecutor(Path.of("setLobby"), new SetLobbyCommand(this.engine));
      this.command.putExecutor(Path.of("spectateplayer"), new SpectatePlayerCommand(this.engine));
   }

   private void registerMetricsCharts(DefaultEngine defaultEngine) {
      this.bukkitMetrics.a(new SingleLineChart("players_playing", () -> {
         int count = 0;

         for (AbstractGameManager abstractGameManager : defaultEngine.getGameManagerRegistry()) {
            count += abstractGameManager.getSessions().getTotalPlayers();
         }

         return count;
      }));
      this.bukkitMetrics.a(new AdvancedPieChart("map_count_by_game", () -> {
         HashMap<String, Integer> map = new HashMap<>();

         for (AbstractGameManager abstractGameManager : defaultEngine.getGameManagerRegistry()) {
            map.put(abstractGameManager.getName(), abstractGameManager.getSessions().getGames().size());
         }

         return map;
      }));
      this.bukkitMetrics.a(new AdvancedPieChart("players_playing_by_game", () -> {
         HashMap<String, Integer> map = new HashMap<>();

         for (AbstractGameManager abstractGameManager : defaultEngine.getGameManagerRegistry()) {
            map.put(abstractGameManager.getName(), abstractGameManager.getSessions().getTotalPlayers());
         }

         return map;
      }));
   }
}
