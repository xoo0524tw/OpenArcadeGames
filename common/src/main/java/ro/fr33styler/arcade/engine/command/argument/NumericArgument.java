package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class NumericArgument extends BaseArgument {
   public NumericArgument(String text) {
      super(text);
   }

   public boolean isConflicting(Argument argument) {
      return argument instanceof NumericArgument;
   }

   public boolean isMatching(String text) {
      try {
         Long.parseLong(text);
         return true;
      } catch (NumberFormatException ex) {
         return false;
      }
   }
}
