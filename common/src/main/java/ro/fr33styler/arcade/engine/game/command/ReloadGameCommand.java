package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class ReloadGameCommand extends BaseCommandExecutor {
   private final AbstractGameManager manager;

   public ReloadGameCommand(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.manager.stop();
      this.manager.start();
      Bukkit.getOnlinePlayers().forEach(player -> VersionAdapters.get().updatePlayerCommands(player));
      sender.sendMessage("§a" + this.manager.getName() + " has been reloaded!");
   }
}
