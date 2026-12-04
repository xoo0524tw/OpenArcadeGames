package ro.fr33styler.arcade.engine.command.argument;

import java.util.Collection;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public abstract class BaseArgument implements Argument {
   private final String a;

   public BaseArgument(String var1) {
      this.a = var1;
   }

   public String getName() {
      return this.a;
   }

   public void getSuggestions(String var1, Collection<String> var2) {
      var2.add("<" + this.a + ">");
   }
}
