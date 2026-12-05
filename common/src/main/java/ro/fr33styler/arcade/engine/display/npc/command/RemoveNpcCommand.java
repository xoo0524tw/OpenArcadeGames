package ro.fr33styler.arcade.engine.display.npc.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.location.Locations;

import java.util.Iterator;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class RemoveNpcCommand extends BaseCommandExecutor {
   private final AbstractGameManager manager;

   public RemoveNpcCommand(AbstractGameManager manager2) {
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
      Location location = player.getEyeLocation();
      Vector vector = location.getDirection();

      for (int index2 = 0; index2 < 20; index2++) {
         location.add(vector);
         Iterator iterator = this.manager.getStorage().getNpcStorage().getNpcs().iterator();

         while (iterator.hasNext()) {
            Location location2 = (Location)iterator.next();
            if (Locations.distanceSquared(location2, location) <= 4.0) {
               iterator.remove();
               this.manager.getEngine().getDisplayManager().removeNpcDisplay(location2);
               this.manager.getStorage().getNpcStorage().save();
               player.sendMessage("§aNPC removed!");
               return;
            }
         }
      }

      player.sendMessage("§cYou must look at the NPC!");
   }
}
