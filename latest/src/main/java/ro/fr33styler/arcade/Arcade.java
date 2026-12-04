package ro.fr33styler.arcade;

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
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.version.VersionSelector;
import ro.fr33styler.arcade.vendor.bstats.BukkitMetrics;
import ro.fr33styler.arcade.vendor.bstats.chart.AdvancedPieChart;
import ro.fr33styler.arcade.vendor.bstats.chart.SingleLineChart;

import java.util.HashMap;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;
import ro.fr33styler.arcade.api.engine.util.Path;

public class Arcade extends JavaPlugin {
   private static void loadConfig0() {
      String.valueOf((Object)"user_id=414128&resource_id=49093&nonce=-1572531866");
   }
   private static final VersionSelector<ServerPlatform> a = VersionSelector.c();
   private Command b;
   private DefaultEngine c;
   private final BukkitMetrics d = new BukkitMetrics(this, 19478);

   @Override
   public void onEnable() {
      this.getLogger().info("\u001b[38;2;255;255;255mThanks for using \u001b[38;2;51;175;103mBlack-Minecraft.com\u001b[0m");
      loadConfig0();
      BasicLogger var1 = new BasicLogger(this.getName());
      ServerPlatform var2 = (ServerPlatform)a.a();
      if (var2 != null) {
         var1.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         var1.sendInfo(this.getName() + " plugin is loading... ");
         var1.sendInfo(" Author: Fr33styler");
         var1.sendInfo(" Version: " + this.getDescription().getVersion());
         var1.sendInfo(" - Loading engine...");
         this.c = new DefaultEngine("arcade", this, this.getDataFolder(), var2);
         this.b = new DefaultCommand(this.c, "Arcade", "arcade", new String[]{"arc"});
         this.b();
         if (this.c.f().d()) {
            var2.a(this.b);
            Bukkit.getScheduler().runTask(this, () -> BukkitCommands.c(this.b));
         } else {
            BukkitCommands.a(this.b);
         }

         this.c.getGameManagerRegistry().a(new BlockPartyManager(this.c));
         this.c.getGameManagerRegistry().a(new BombLobbersManager(this.c));
         this.c.getGameManagerRegistry().a(new MiniWallsManager(this.c));
         this.c.getGameManagerRegistry().a(new PartyGamesManager(this.c));
         this.c.getGameManagerRegistry().a(new PropHuntManager(this.c));
         this.c.getGameManagerRegistry().a(new QuakeManager(this.c));
         this.c.getGameManagerRegistry().a(new SpleggManager(this.c));
         this.c.getGameManagerRegistry().a(new TempleRunManager(this.c));
         this.c.getGameManagerRegistry().a(new TNTTagManager(this.c));
         this.c.getGameManagerRegistry().a(new TNTRunManager(this.c));
         this.c.start();
         this.a(this.c);
         var1.sendInfo(this.getName() + " has been loaded!");
         var1.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
      } else {
         var1.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         var1.sendInfo(this.getName() + " only works for: ");

         for (String var6 : a.b()) {
            var1.sendInfo(" - " + var6);
         }

         var1.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         super.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      if (this.c != null) {
         BasicLogger var1 = this.a().getLogger();
         var1.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
         var1.sendInfo(this.getName() + " plugin is unloading... ");
         this.c.stop();
         if (this.b != null) {
            if (this.c.f().d()) {
               this.c.k().b(this.b);
            } else {
               BukkitCommands.b(this.b);
            }
         }

         var1.sendInfo("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
      }
   }

   public DefaultEngine a() {
      return this.c;
   }

   private void b() {
      this.b.putExecutor(Path.of("leaderboard", "add"), new AddLeaderboardCommand(this.c));
      this.b.putExecutor(Path.of("leaderboard", "addToggler"), new AddLeaderboardToggleCommand(this.c));
      this.b.putExecutor(Path.of("leaderboard", "removeToggler"), new RemoveLeaderboardToggleCommand(this.c));
      this.b.putExecutor(Path.of("leaderboard", "remove"), new RemoveLeaderboardCommand(this.c));
      this.b.putExecutor(Path.of("addon", "list"), new ListAddonsCommand(this.c.getAddonManager()));
      this.b.putExecutor(Path.of("addon", "delete"), new ManageAddonCommand(this.c.getAddonManager()));
      this.b.putExecutor(Path.of("addon", "repository", "download"), new InstallAddonCommand(this.c.getAddonManager()));
      this.b.putExecutor(Path.of("addon", "repository", "refresh"), new RefreshAddonRepositoryCommand(this.c.getAddonManager()));
      this.b.putExecutor(Path.of("addon", "repository", "list"), new AddonRepositoryAllCommand(this.c.getAddonManager()));
      this.b.putExecutor(Path.of("addon", "repository", "list"), new AddonRepositoryPageCommand(this.c.getAddonManager()));
      this.b.putExecutor(Path.of("autojoin", "addHub"), new AddRemoteJoinCommand(this.c));
      this.b.putExecutor(Path.of("autojoin", "removeHub"), new RemoveRemoteJoinCommand(this.c));
      this.b.putExecutor(Path.of("autojoin", "addHub"), new AddRemoteJoinCommand(this.c));
      this.b.putExecutor(Path.of("autojoin", "removeHub"), new RemoveRemoteJoinCommand(this.c));
      this.b.putExecutor(Path.of("reload"), new ReloadEngineCommand(this.c));
      this.b.putExecutor(Path.of("quickjoin"), new QuickJoinCommand(this.c));
      this.b.putExecutor(Path.of("setLobby"), new SetLobbyCommand(this.c));
      this.b.putExecutor(Path.of("spectateplayer"), new SpectatePlayerCommand(this.c));
   }

   private void a(DefaultEngine var1) {
      this.d.a(new SingleLineChart("players_playing", () -> {
         int var1x = 0;

         for (AbstractGameManager var3 : var1.getGameManagerRegistry()) {
            var1x += var3.getSessions().i();
         }

         return var1x;
      }));
      this.d.a(new AdvancedPieChart("map_count_by_game", () -> {
         HashMap var1x = new HashMap();

         for (AbstractGameManager var3 : var1.getGameManagerRegistry()) {
            var1x.put(var3.getName(), var3.getSessions().d().size());
         }

         return var1x;
      }));
      this.d.a(new AdvancedPieChart("players_playing_by_game", () -> {
         HashMap var1x = new HashMap();

         for (AbstractGameManager var3 : var1.getGameManagerRegistry()) {
            var1x.put(var3.getName(), var3.getSessions().i());
         }

         return var1x;
      }));
   }
}
