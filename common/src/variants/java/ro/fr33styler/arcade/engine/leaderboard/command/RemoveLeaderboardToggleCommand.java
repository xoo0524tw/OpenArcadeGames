package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RemoveLeaderboardToggleCommand extends BaseCommandExecutor {
   private final DefaultEngine b;

   public RemoveLeaderboardToggleCommand(DefaultEngine var1) {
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
      List var7 = this.b.h().c();
      LeaderboardToggle var8 = (LeaderboardToggle)ViewDistance.a(var6, var7, LeaderboardToggle::b);
      if (var8 == null) {
         var5.sendMessage("§cYou must look at the toggler!");
      } else {
         var7.remove(var8);

         for (DefaultUser var10 : this.b.getUsers()) {
            var10.b(var8);
         }

         for (String var13 : var8.c().b()) {
            LeaderboardGroup var11 = (LeaderboardGroup)this.b.h().b().get(var13);
            if (var11 != null) {
               this.b.getUsers().c(var11);
            }
         }

         this.b.c().c().remove(var8.a());
         this.b.c().f();
         var5.sendMessage("§aThe toggler has been removed!");
      }
   }
}
