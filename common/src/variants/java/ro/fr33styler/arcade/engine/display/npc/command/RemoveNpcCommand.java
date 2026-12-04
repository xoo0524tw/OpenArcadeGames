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
   private final AbstractGameManager b;

   public RemoveNpcCommand(AbstractGameManager var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.getId() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      Location var6 = var5.getEyeLocation();
      Vector var7 = var6.getDirection();

      for (int var8 = 0; var8 < 20; var8++) {
         var6.add(var7);
         Iterator var9 = this.b.BAsBombLobbersStorage().b().a().iterator();

         while (var9.hasNext()) {
            Location var10 = (Location)var9.next();
            if (Locations.b(var10, var6) <= 4.0) {
               var9.remove();
               this.b.d().h().b(var10);
               this.b.BAsBombLobbersStorage().b().c();
               var5.sendMessage("§aNPC removed!");
               return;
            }
         }
      }

      var5.sendMessage("§cYou must look at the NPC!");
   }
}
