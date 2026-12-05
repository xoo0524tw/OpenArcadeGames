package ro.fr33styler.arcade.engine.command.argument;

import java.util.Collection;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public abstract class BaseArgument implements Argument {
   private final String a;

   public BaseArgument(String text) {
      this.a = text;
   }

   public String getName() {
      return this.a;
   }

   public void getSuggestions(String text, Collection<String> collection) {
      collection.add("<" + this.a + ">");
   }
}
