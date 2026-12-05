package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LeaveGameCommand extends BaseCommandExecutor {
   private final DefaultEngine engine;

   public LeaveGameCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender sender) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c((Player)sender);
      return defaultUser != null && defaultUser.isInGame();
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null && defaultUser.isInGame()) {
         defaultUser.getGamer().leave();
         defaultUser.sendMessage(this.engine.getMessages().getGameYouLeft());
      }
   }
}
