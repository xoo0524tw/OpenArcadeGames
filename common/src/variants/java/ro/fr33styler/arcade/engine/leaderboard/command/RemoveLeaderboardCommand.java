package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RemoveLeaderboardCommand extends BaseCommandExecutor {
   private final DefaultEngine b;

   public RemoveLeaderboardCommand(DefaultEngine var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      Location var6 = var5.getEyeLocation();
      Collection var7 = this.b.h().b().values();
      LeaderboardGroup var8 = (LeaderboardGroup)ViewDistance.a(var6, var7, LeaderboardGroup::b);
      if (var8 == null) {
         var5.sendMessage("§cYou must look at the leaderboard!");
      } else {
         var7.remove(var8);

         for (DefaultUser var10 : this.b.getUsers()) {
            var10.b(var8);
         }

         this.b.c().b().remove(var8.a());
         this.b.c().f();
         this.b.h().g();
         this.b.getUsers().c(var8);
         var5.sendMessage("§aThe leaderboard has been removed!");
      }
   }
}
