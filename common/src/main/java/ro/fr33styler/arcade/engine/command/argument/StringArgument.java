package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class StringArgument extends BaseArgument {
   public StringArgument(String var1) {
      super(var1);
   }

   public boolean isMatching(String var1) {
      return true;
   }

   public boolean isConflicting(Argument var1) {
      return var1 instanceof StringArgument;
   }
}
