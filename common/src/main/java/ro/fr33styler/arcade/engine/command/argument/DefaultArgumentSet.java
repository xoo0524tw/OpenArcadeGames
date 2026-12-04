package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class DefaultArgumentSet implements ArgumentSet {
   private final Argument[] a;

   public DefaultArgumentSet(Argument... var1) {
      this.a = var1;
   }

   public int size() {
      return this.a.length;
   }

   public boolean has(int var1) {
      return this.a.length > var1 && var1 >= 0;
   }

   public Argument get(int var1) {
      return this.has(var1) ? this.a[var1] : null;
   }

   public boolean isConflicting(ArgumentSet var1) {
      if (var1.size() != this.size()) {
         return false;
      }

      for (int var2 = 0; var2 < this.size(); var2++) {
         if (!this.a[var2].isConflicting(var1.get(var2))) {
            return false;
         }
      }

      return true;
   }

   public boolean isMatching(String[] var1, int var2) {
      if (var1.length - var2 != this.size()) {
         return false;
      }

      for (int var3 = 0; var3 < this.size(); var3++) {
         if (!this.a[var3].isMatching(var1[var3 + var2])) {
            return false;
         }
      }

      return true;
   }

   public boolean isPartialMatching(String[] var1, int var2) {
      if (var1.length - var2 > this.size()) {
         return false;
      }

      for (int var3 = var2; var3 < var1.length; var3++) {
         String var4 = var1[var3];
         if (var4.isEmpty() || var3 == var1.length - 1) {
            return true;
         }

         if (!this.a[var3 - var2].isMatching(var4)) {
            return false;
         }
      }

      return true;
   }
}
