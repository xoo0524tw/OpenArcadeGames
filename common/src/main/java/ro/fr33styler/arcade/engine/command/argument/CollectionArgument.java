package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;

public class CollectionArgument extends StringArgument {
   private final Collection<String> a;
   private final String b;

   public CollectionArgument(String var1, String var2, Collection<String> var3) {
      super(var1);
      this.b = var2;
      this.a = var3;
   }

   @Override
   public boolean isMatching(String var1) {
      if (this.b == null) {
         for (String var3 : this.a) {
            if (var3.equalsIgnoreCase(var1)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public void getSuggestions(String var1, Collection<String> var2) {
      for (String var4 : this.a) {
         if (Strings.a(var4, var1, true)) {
            var2.add(var4);
         }
      }

      if (this.b != null) {
         var2.add(this.b);
      }
   }
}
