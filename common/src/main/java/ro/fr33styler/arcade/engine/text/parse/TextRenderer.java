package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.engine.text.CompositeText;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.VariableText;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;

public final class TextRenderer {
   public static final Text a = new VariableText("");

   public static List<String> a(List<Text> var0, Context var1) {
      ArrayList var2 = new ArrayList(var0.size());
      a(var2, var0, var1);
      return var2;
   }

   public static void a(List<String> var0, List<Text> var1, Context var2) {
      for (Text var4 : var1) {
         String var5 = var4.a(var2);
         if (!var5.isEmpty()) {
            var0.add(var5);
         }
      }
   }

   static void a(StringBuilder var0, List<Text> var1) {
      if (!var0.isEmpty()) {
         var1.add(new VariableText(var0.toString()));
         var0.setLength(0);
      }
   }

   static TextParseResult a(StringBuilder var0, List<Text> var1, int var2) {
      a(var0, var1);
      Object var3 = a;
      if (var1.size() == 1) {
         var3 = (Text)var1.get(0);
      } else if (var1.size() > 1) {
         var3 = new CompositeText(var1.toArray(new Text[var1.size()]));
      }

      return new TextParseResult((Text)var3, var2);
   }
}
