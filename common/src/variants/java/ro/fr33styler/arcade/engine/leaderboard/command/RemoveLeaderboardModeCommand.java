package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class RemoveLeaderboardModeCommand implements CommandExecutor {
   private final AbstractGameManager a;
   private final ArgumentSet b;

   public RemoveLeaderboardModeCommand(AbstractGameManager var1) {
      this.a = var1;
      if (var1.y().isEmpty()) {
         this.b = BaseCommandExecutor.a;
      } else {
         this.b = new DefaultArgumentSet(new Argument[]{new CollectionArgument("mode", null, var1.y().keySet())});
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
      Collection var7 = this.a.d().h().b().values();
      LeaderboardGroup var8 = (LeaderboardGroup)ViewDistance.a(var6, var7, LeaderboardGroup::b);
      if (var8 == null) {
         var5.sendMessage("§cYou must look at the leaderboard!");
      } else {
         LeaderboardSource var9 = (LeaderboardSource)var8.d().remove(this.a.y().isEmpty() ? this.a.getName() : var3[var4]);
         if (var9 == null) {
            var5.sendMessage("§cThe leaderboard doesn't have this mode!");
         } else {
            this.a.BAsBombLobbersStorage().d().a().entrySet().removeIf(var1x -> var1x.getValue() == var9.a());
            this.a.BAsBombLobbersStorage().d().c();
            this.a.d().h().a(var8);
            var5.sendMessage("§aThe mode has been removed!");
         }
      }
   }
}
