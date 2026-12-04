package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;

import java.util.Arrays;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class AddLeaderboardToggleCommand implements CommandExecutor {
   private final DefaultEngine a;
   private final DefaultArgumentSet b = new DefaultArgumentSet(new Argument[]{new StringArgument("id1,id2,id3,...")});

   public AddLeaderboardToggleCommand(DefaultEngine var1) {
      this.a = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public DefaultArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      String var5 = var3[var4];
      Player var6 = (Player)var1;
      Location var7 = var6.getLocation();
      int var9 = 0;

      String var8;
      while (this.a.c().c().containsKey(var8 = String.valueOf(var9))) {
         var9++;
      }

      LeaderboardToggleSettings var10 = new LeaderboardToggleSettings();
      var10.a(var7);
      var10.b().addAll(Arrays.asList(var5.split(",")));
      this.a.h().a(var8, var10);
      this.a.c().c().put(var8, var10);
      this.a.c().f();
      var6.sendMessage("§aToggler added!");
   }
}
