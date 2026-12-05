package ro.fr33styler.arcade.engine.display.npc.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AddNpcCommand extends BaseCommandExecutor {
   private final AbstractGameManager manager;

   public AddNpcCommand(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      if (this.manager.getEngine().getDisplayManager().getNpcDisplay(player.getLocation()) != null) {
         player.sendMessage("§cYou can only have 1 npc on the same location!");
      } else {
         Location location = player.getLocation();
         this.manager.spawnNpcDisplay(location);
         this.manager.getStorage().getNpcStorage().getNpcs().add(location);
         this.manager.getStorage().getNpcStorage().save();
         player.sendMessage("§aNPC added!");
      }
   }
}
