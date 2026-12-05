package ro.fr33styler.arcade.engine.command.help;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.command.CommandNode;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class HelpListCommand extends HelpCommand {
   private final CommandNode commandNode;

   public HelpListCommand(CommandNode commandNode2) {
      this.commandNode = commandNode2;
   }

   public ArgumentSet getArguments() {
      return BaseCommandExecutor.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.sendHelpPage(sender, this.commandNode, text, 1);
   }
}
