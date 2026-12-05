package ro.fr33styler.arcade.engine.command.admin;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;

import org.bukkit.command.CommandSender;

public class ReloadEngineCommand extends BaseCommandExecutor {
   private final DefaultEngine engine;

   public ReloadEngineCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.engine.getNamespace() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.engine.getPlugin().onDisable();
      this.engine.getPlugin().onEnable();
      sender.sendMessage("§a" + this.engine.getPlugin().getName() + " has been reloaded!");
   }
}
