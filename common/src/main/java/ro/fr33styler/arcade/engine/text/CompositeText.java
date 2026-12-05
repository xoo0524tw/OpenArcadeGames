package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.api.engine.text.Context;

public class CompositeText implements Text {
   private final Text[] texts;

   public CompositeText(Text... texts2) {
      this.texts = texts2;
   }

   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();

      for (Text text : this.texts) {
         stringBuilder.append(text.toString());
      }

      return stringBuilder.toString();
   }

   public String render(Context context) {
      StringBuilder stringBuilder = new StringBuilder();

      for (Text text : this.texts) {
         stringBuilder.append(text.render(context));
      }

      return stringBuilder.toString();
   }
}
