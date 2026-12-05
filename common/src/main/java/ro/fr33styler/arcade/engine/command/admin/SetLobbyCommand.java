package ro.fr33styler.arcade.engine.command.admin;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetLobbyCommand extends BaseCommandExecutor {
   private final DefaultEngine engine;

   public SetLobbyCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.engine.getNamespace() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      this.engine.getDatabaseManager().setLobby(player.getLocation());
      this.engine.getDatabaseManager().saveConfig();
      player.sendMessage("§aThe lobby has been set!");
   }
}
