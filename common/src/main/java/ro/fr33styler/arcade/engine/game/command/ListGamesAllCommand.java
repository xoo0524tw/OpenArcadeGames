package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class ListGamesAllCommand extends ListGamesCommand {
   public ListGamesAllCommand(AbstractGameManager abstractGameManager) {
      super(abstractGameManager);
   }

   public ArgumentSet getArguments() {
      return BaseCommandExecutor.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin") || sender.hasPermission(this.manager.getId() + ".moderator");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.sendList(sender, text, 1);
   }
}
