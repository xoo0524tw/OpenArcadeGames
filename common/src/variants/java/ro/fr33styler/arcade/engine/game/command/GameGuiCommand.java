package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GameGuiCommand extends BaseCommandExecutor {
   private final AbstractGameManager b;

   public GameGuiCommand(AbstractGameManager var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      DefaultUser var5 = (DefaultUser)this.b.d().getUsers().c((Player)var1);
      if (var5 != null) {
         var5.a(this.b.e().page());
      }
   }
}
