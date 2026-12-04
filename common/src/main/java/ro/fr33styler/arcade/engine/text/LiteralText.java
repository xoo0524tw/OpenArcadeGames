package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class LiteralText implements Text {
   private final String a;

   public LiteralText(String var1) {
      this.a = var1;
   }

   @Override
   public String toString() {
      return "%" + this.a + "%";
   }

   public String a(Context var1) {
      String var2 = var1.getVariable(this.a);
      return var2 == null ? this.toString() : var2;
   }
}
