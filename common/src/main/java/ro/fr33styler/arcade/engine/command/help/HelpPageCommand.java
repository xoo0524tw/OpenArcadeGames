package ro.fr33styler.arcade.engine.command.help;

import ro.fr33styler.arcade.engine.command.CommandNode;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class HelpPageCommand extends HelpCommand {
   private final CommandNode a;
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new StringArgument("page")});

   public HelpPageCommand(CommandNode var1) {
      this.a = var1;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      try {
         int var5 = Integer.parseInt(var3[var4]);
         this.a(var1, this.a, var2, var5);
      } catch (NumberFormatException var6) {
         var1.sendMessage("§cThe page must be a number!");
      }
   }
}
