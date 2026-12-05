package ro.fr33styler.arcade.engine.text;

import ro.fr33styler.arcade.support.text.Strings;

import ro.fr33styler.arcade.api.engine.text.Context;

public class VariableText implements Text {
   private final String a;

   public VariableText(String text) {
      this.a = Strings.a(text);
   }

   @Override
   public String toString() {
      return Strings.c(this.a).replace('§', '&');
   }

   public String a(Context context) {
      return this.a;
   }
}
