package ro.fr33styler.arcade.engine.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;

import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public abstract class BaseCommandExecutor implements CommandExecutor {
   public static final ArgumentSet arguments = new DefaultArgumentSet(new Argument[0]);

   public final ArgumentSet getArguments() {
      return arguments;
   }
}
