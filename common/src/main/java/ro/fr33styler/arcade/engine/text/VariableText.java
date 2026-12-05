package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.support.text.Strings;

import ro.fr33styler.arcade.api.engine.text.Context;

public class VariableText implements Text {
   private final String text;

   public VariableText(String text) {
      this.text = Strings.colorize(text);
   }

   @Override
   public String toString() {
      return Strings.stripHexColors(this.text).replace('§', '&');
   }

   public String render(Context context) {
      return this.text;
   }
}
