package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GameGuiCommand extends BaseCommandExecutor {
   private final AbstractGameManager manager;

   public GameGuiCommand(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().c((Player)sender);
      if (defaultUser != null) {
         defaultUser.openMenu(this.manager.getMenuPage().page());
      }
   }
}
