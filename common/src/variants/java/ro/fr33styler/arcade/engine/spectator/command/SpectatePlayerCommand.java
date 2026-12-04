package ro.fr33styler.arcade.engine.spectator.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.PlayerArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class SpectatePlayerCommand implements CommandExecutor {
   private final DefaultEngine a;
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public SpectatePlayerCommand(DefaultEngine var1) {
      this.a = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.b() + ".spectate.player");
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   private void a(Player var1, Session var2) {
      DefaultUser var3 = (DefaultUser)this.a.getUsers().c(var1);
      if (var3 != null) {
         if (var2 == null) {
            var3.sendMessage("§cThe player is not in game!");
         } else {
            Result var4 = var2.canSpectate(var3);
            if (var4.successful()) {
               var2.addSpectator(var3);
            } else {
               var3.sendMessage(var4.errorMessage());
            }
         }
      }
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      String var5 = var3[var4];

      for (AbstractGameManager var7 : this.a.getGameManagerRegistry()) {
         for (Session var9 : var7.getSessions().f().values()) {
            if (var9.getStatus().playersNames().contains(var5)) {
               this.a((Player)var1, var9);
               return;
            }
         }
      }

      var1.sendMessage("§cThe player is not in game!");
   }
}
