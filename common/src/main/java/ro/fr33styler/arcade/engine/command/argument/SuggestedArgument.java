package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

public class SuggestedArgument extends StringArgument {
   private final Consumer<Consumer<String>> a;

   public SuggestedArgument(String var1, Consumer<Consumer<String>> var2) {
      super(var1);
      this.a = var2;
   }

   @Override
   public boolean isMatching(String var1) {
      AtomicBoolean var2 = new AtomicBoolean();
      this.a.accept(var2x -> {
         if (var2x.equalsIgnoreCase(var1)) {
            var2.set(true);
         }
      });
      return var2.get();
   }

   @Override
   public void getSuggestions(String var1, Collection<String> var2) {
      this.a.accept(var2x -> {
         if (Strings.a(var2x, var1, true)) {
            var2.add(var2x);
         }
      });
   }
}
