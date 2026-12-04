package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LeaveGameCommand extends BaseCommandExecutor {
   private final DefaultEngine b;

   public LeaveGameCommand(DefaultEngine var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender var1) {
      DefaultUser var2 = (DefaultUser)this.b.getUsers().c((Player)var1);
      return var2 != null && var2.isInGame();
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      DefaultUser var6 = (DefaultUser)this.b.getUsers().c(var5);
      if (var6 != null && var6.isInGame()) {
         var6.getGamer().leave();
         var6.sendMessage(this.b.g().e());
      }
   }
}
