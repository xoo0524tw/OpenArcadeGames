package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class ConditionalText implements Text {
   private final Text text;
   private final Text falseText;
   private final String condition;

   public ConditionalText(String text2, Text text4, Text text32) {
      this.text = text4;
      this.falseText = text32;
      this.condition = text2;
   }

   @Override
   public String toString() {
      return "<" + this.condition + "=" + this.text.toString() + "#" + this.falseText.toString() + ">";
   }

   public String render(Context context) {
      Boolean booleanValue = context.getCondition(this.condition);
      if (booleanValue == null) {
         return this.toString();
      } else {
         return booleanValue ? this.text.render(context) : this.falseText.render(context);
      }
   }
}
