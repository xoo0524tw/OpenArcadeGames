package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;

public class CollectionArgument extends StringArgument {
   private final Collection<String> options;
   private final String fallbackSuggestion;

   public CollectionArgument(String text, String text2, Collection<String> collection) {
      super(text);
      this.fallbackSuggestion = text2;
      this.options = collection;
   }

   @Override
   public boolean isMatching(String text) {
      if (this.fallbackSuggestion == null) {
         for (String text2 : this.options) {
            if (text2.equalsIgnoreCase(text)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public void getSuggestions(String text, Collection<String> collection) {
      for (String text2 : this.options) {
         if (Strings.startsWith(text2, text, true)) {
            collection.add(text2);
         }
      }

      if (this.fallbackSuggestion != null) {
         collection.add(this.fallbackSuggestion);
      }
   }
}
