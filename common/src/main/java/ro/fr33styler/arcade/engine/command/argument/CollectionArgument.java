package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;

public class CollectionArgument extends StringArgument {
   private final Collection<String> a;
   private final String b;

   public CollectionArgument(String text, String text2, Collection<String> collection) {
      super(text);
      this.b = text2;
      this.a = collection;
   }

   @Override
   public boolean isMatching(String text) {
      if (this.b == null) {
         for (String text2 : this.a) {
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
      for (String text2 : this.a) {
         if (Strings.a(text2, text, true)) {
            collection.add(text2);
         }
      }

      if (this.b != null) {
         collection.add(this.b);
      }
   }
}
