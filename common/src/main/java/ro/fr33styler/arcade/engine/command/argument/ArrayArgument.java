package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;

public class ArrayArgument extends StringArgument {
   public final String[] a;
   private final String b;

   public ArrayArgument(String var1, String var2, String... var3) {
      super(var1);
      this.b = var2;
      this.a = (String[])var3.clone();
   }

   @Override
   public boolean isMatching(String var1) {
      if (this.b == null) {
         for (String var5 : this.a) {
            if (var5.equalsIgnoreCase(var1)) {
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
      for (String var6 : this.a) {
         if (Strings.a(var6, var1, true)) {
            var2.add(var6);
         }
      }

      if (this.b != null) {
         var2.add(this.b);
      }
   }
}
