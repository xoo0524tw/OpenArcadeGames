package ro.fr33styler.arcade.engine.command.help;

import ro.fr33styler.arcade.engine.command.CommandNode;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class HelpPageCommand extends HelpCommand {
   private final CommandNode commandNode;
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new StringArgument("page")});

   public HelpPageCommand(CommandNode commandNode2) {
      this.commandNode = commandNode2;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      try {
         int index2 = Integer.parseInt(texts[index]);
         this.sendHelpPage(sender, this.commandNode, text, index2);
      } catch (NumberFormatException ex) {
         sender.sendMessage("§cThe page must be a number!");
      }
   }
}
