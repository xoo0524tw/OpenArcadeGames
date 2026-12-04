package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class AddLeaderboardCommand implements CommandExecutor {
   private final DefaultEngine a;
   private final DefaultArgumentSet b = new DefaultArgumentSet(new Argument[]{new StringArgument("id")});

   public AddLeaderboardCommand(DefaultEngine var1) {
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
      if (this.a.c().b().containsKey(var5)) {
         var6.sendMessage("§cThe id is already in use!");
      } else {
         Location var7 = var6.getLocation();
         this.a.h().a(var5, var7);
         LeaderboardGroup var8 = (LeaderboardGroup)this.a.h().b().get(var5);

         for (AbstractGameManager var10 : this.a.getGameManagerRegistry()) {
            for (GameLeaderboardSettings var12 : var10.BAsBombLobbersStorage().d().a().values()) {
               if (var12.a().equals(var8.a()) && var10.z().containsKey(var12.c())) {
                  LeaderboardSource var13 = var10.a(var12);
                  var8.d().put(var13.a().b(), var13);
                  var13.d();
               }
            }
         }

         this.a.h().g();
         this.a.getUsers().c(var8);
         this.a.c().b().put(var5, var7);
         this.a.c().f();
         var6.sendMessage("§aLeaderboard added!");
      }
   }
}
