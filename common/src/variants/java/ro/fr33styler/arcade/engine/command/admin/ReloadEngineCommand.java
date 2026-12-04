package ro.fr33styler.arcade.engine.command.admin;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;

import org.bukkit.command.CommandSender;

public class ReloadEngineCommand extends BaseCommandExecutor {
   private final DefaultEngine b;

   public ReloadEngineCommand(DefaultEngine var1) {
      this.b = var1;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.b() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.b.getPlugin().onDisable();
      this.b.getPlugin().onEnable();
      var1.sendMessage("§a" + this.b.getPlugin().getName() + " has been reloaded!");
   }
}
