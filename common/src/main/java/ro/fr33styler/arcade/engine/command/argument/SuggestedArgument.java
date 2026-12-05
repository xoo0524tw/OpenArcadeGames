package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

public class SuggestedArgument extends StringArgument {
   private final Consumer<Consumer<String>> a;

   public SuggestedArgument(String text, Consumer<Consumer<String>> consumer) {
      super(text);
      this.a = consumer;
   }

   @Override
   public boolean isMatching(String text) {
      AtomicBoolean atomicBoolean = new AtomicBoolean();
      this.a.accept(text2 -> {
         if (text2.equalsIgnoreCase(text)) {
            atomicBoolean.set(true);
         }
      });
      return atomicBoolean.get();
   }

   @Override
   public void getSuggestions(String text, Collection<String> collection) {
      this.a.accept(text2 -> {
         if (Strings.a(text2, text, true)) {
            collection.add(text2);
         }
      });
   }
}
