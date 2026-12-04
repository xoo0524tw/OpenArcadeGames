package ro.fr33styler.arcade.engine.display.npc.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AddNpcCommand extends BaseCommandExecutor {
   private final AbstractGameManager b;

   public AddNpcCommand(AbstractGameManager var1) {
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
      if (this.b.d().h().a(var5.getLocation()) != null) {
         var5.sendMessage("§cYou can only have 1 npc on the same location!");
      } else {
         Location var6 = var5.getLocation();
         this.b.a(var6);
         this.b.BAsBombLobbersStorage().b().a().add(var6);
         this.b.BAsBombLobbersStorage().b().c();
         var5.sendMessage("§aNPC added!");
      }
   }
}
