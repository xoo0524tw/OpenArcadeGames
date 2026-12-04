package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class ConditionalText implements Text {
   private final Text a;
   private final Text b;
   private final String c;

   public ConditionalText(String var1, Text var2, Text var3) {
      this.a = var2;
      this.b = var3;
      this.c = var1;
   }

   @Override
   public String toString() {
      return "<" + this.c + "=" + this.a.toString() + "#" + this.b.toString() + ">";
   }

   public String a(Context var1) {
      Boolean var2 = var1.getCondition(this.c);
      if (var2 == null) {
         return this.toString();
      } else {
         return var2 ? this.a.a(var1) : this.b.a(var1);
      }
   }
}
