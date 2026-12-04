package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class NumericArgument extends BaseArgument {
   public NumericArgument(String var1) {
      super(var1);
   }

   public boolean isConflicting(Argument var1) {
      return var1 instanceof NumericArgument;
   }

   public boolean isMatching(String var1) {
      try {
         Long.parseLong(var1);
         return true;
      } catch (NumberFormatException var3) {
         return false;
      }
   }
}
