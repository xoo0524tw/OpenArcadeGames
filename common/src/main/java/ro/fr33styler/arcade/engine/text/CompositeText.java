package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class CompositeText implements Text {
   private final Text[] a;

   public CompositeText(Text... var1) {
      this.a = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (Text var5 : this.a) {
         var1.append(var5.toString());
      }

      return var1.toString();
   }

   public String a(Context var1) {
      StringBuilder var2 = new StringBuilder();

      for (Text var6 : this.a) {
         var2.append(var6.a(var1));
      }

      return var2.toString();
   }
}
