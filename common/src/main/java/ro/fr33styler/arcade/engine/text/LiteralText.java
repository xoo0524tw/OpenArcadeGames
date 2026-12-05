package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class LiteralText implements Text {
   private final String a;

   public LiteralText(String text) {
      this.a = text;
   }

   @Override
   public String toString() {
      return "%" + this.a + "%";
   }

   public String a(Context context) {
      String text = context.getVariable(this.a);
      return text == null ? this.toString() : text;
   }
}
