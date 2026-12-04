package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddLeaderboardModeCommand implements CommandExecutor {
   private final AbstractGameManager a;
   private final ArgumentSet b;

   public AddLeaderboardModeCommand(AbstractGameManager var1) {
      this.a = var1;
      CollectionArgument var2 = new CollectionArgument("type", null, var1.z().keySet());
      if (var1.y().isEmpty()) {
         this.b = new DefaultArgumentSet(new Argument[]{var2});
      } else {
         this.b = new DefaultArgumentSet(new Argument[]{var2, new CollectionArgument("mode", null, var1.y().keySet())});
      }
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getId() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      Location var6 = var5.getEyeLocation();
      String var7 = var3[var4];
      String var8 = this.a.y().isEmpty() ? this.a.getName() : var3[var4 + 1];
      Collection var9 = this.a.d().h().b().values();
      LeaderboardGroup var10 = (LeaderboardGroup)ViewDistance.a(var6, var9, LeaderboardGroup::b);
      if (var10 == null) {
         var5.sendMessage("§cYou must look at the leaderboard!");
      } else if (var10.d().containsKey(var8)) {
         var5.sendMessage("§cThe leaderboard already has this mode!");
      } else {
         GameLeaderboardSettings var11 = new GameLeaderboardSettings();
         var11.a(var10.a());
         var11.b(var8);
         var11.c(var7);
         var11.a(var10.b());
         LeaderboardSource var12 = this.a.a(var11);
         var10.d().put(var8, var12);
         var12.d();
         int var13 = 0;

         while (this.a.BAsBombLobbersStorage().d().a().containsKey(String.valueOf(var13))) {
            var13++;
         }

         this.a.BAsBombLobbersStorage().d().a().put(String.valueOf(var13), var11);
         this.a.BAsBombLobbersStorage().d().c();
         this.a.d().h().a(var10);
         var1.sendMessage("§aThe mode has been added!");
      }
   }
}
