package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class StringArgument extends BaseArgument {
   public StringArgument(String text) {
      super(text);
   }

   public boolean isMatching(String text) {
      return true;
   }

   public boolean isConflicting(Argument argument) {
      return argument instanceof StringArgument;
   }
}
