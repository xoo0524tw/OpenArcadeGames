package ro.fr33styler.arcade.engine.command.admin;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetLobbyCommand extends BaseCommandExecutor {
   private final DefaultEngine b;

   public SetLobbyCommand(DefaultEngine var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.b() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      this.b.c().a(var5.getLocation());
      this.b.c().f();
      var5.sendMessage("§aThe lobby has been set!");
   }
}
