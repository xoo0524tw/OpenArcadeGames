package ro.fr33styler.arcade.engine.command.help;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.command.CommandNode;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class HelpListCommand extends HelpCommand {
   private final CommandNode a;

   public HelpListCommand(CommandNode var1) {
      this.a = var1;
   }

   public ArgumentSet getArguments() {
      return BaseCommandExecutor.a;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.a(var1, this.a, var2, 1);
   }
}
