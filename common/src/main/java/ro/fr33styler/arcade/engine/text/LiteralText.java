package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class LiteralText implements Text {
   private final String variable;

   public LiteralText(String text) {
      this.variable = text;
   }

   @Override
   public String toString() {
      return "%" + this.variable + "%";
   }

   public String render(Context context) {
      String text = context.getVariable(this.variable);
      return text == null ? this.toString() : text;
   }
}
