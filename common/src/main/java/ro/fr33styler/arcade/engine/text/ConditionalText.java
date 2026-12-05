package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class ConditionalText implements Text {
   private final Text text;
   private final Text text3;
   private final String c;

   public ConditionalText(String text2, Text text4, Text text32) {
      this.text = text4;
      this.text3 = text32;
      this.c = text2;
   }

   @Override
   public String toString() {
      return "<" + this.c + "=" + this.text.toString() + "#" + this.text3.toString() + ">";
   }

   public String a(Context context) {
      Boolean booleanValue = context.getCondition(this.c);
      if (booleanValue == null) {
         return this.toString();
      } else {
         return booleanValue ? this.text.a(context) : this.text3.a(context);
      }
   }
}
