package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.engine.text.ConditionalText;
import ro.fr33styler.arcade.engine.text.LiteralText;
import ro.fr33styler.arcade.engine.text.Text;

import java.util.ArrayList;
import java.util.List;

public class TextParser {
   public static Text a(String var0) {
      return a(var0.toCharArray(), 0, '\u0000').text();
   }

   public static List<Text> a(String... var0) {
      ArrayList var1 = new ArrayList(var0.length);

      for (String var5 : var0) {
         var1.add(a(var5));
      }

      return var1;
   }

   private static TextParseResult a(char[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         char var4 = var0[var3];
         if (var4 == ' ') {
            return null;
         }

         if (var1 != var3 && var4 == TextSyntaxSettings.a.a()) {
            return new TextParseResult(new LiteralText(var2.toString()), var3);
         }

         var2.append(var4);
      }

      return null;
   }

   private static TextParseResult a(StringBuilder var0, char[] var1, int var2) {
      TextParseResult var3 = a(var1, var2 + 1, TextSyntaxSettings.a.d());
      if (var3 == null) {
         return null;
      }

      TextParseResult var4 = a(var1, var3.position() + 1, TextSyntaxSettings.a.e());
      return var4 == null ? null : new TextParseResult(new ConditionalText(var0.toString(), var3.text(), var4.text()), var4.position());
   }

   private static TextParseResult b(char[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1 + 1; var3 < var0.length; var3++) {
         char var4 = var0[var3];
         if (var4 == TextSyntaxSettings.a.c()) {
            return a(var2, var0, var3);
         }

         var2.append(var4);
      }

      return null;
   }

   private static TextParseResult c(char[] var0, int var1) {
      char var2 = var0[var1];
      if (var2 == TextSyntaxSettings.a.a()) {
         return a(var0, var1 + 1);
      } else {
         return var2 == TextSyntaxSettings.a.b() ? b(var0, var1) : null;
      }
   }

   private static int a(char[] var0, int var1, StringBuilder var2, List<Text> var3) {
      TextParseResult var4 = c(var0, var1);
      if (var4 == null) {
         var2.append(var0[var1]);
         return var1;
      } else {
         TextRenderer.a(var2, var3);
         var3.add(var4.text());
         return var4.position();
      }
   }

   private static TextParseResult a(char[] var0, int var1, char var2) {
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();

      for (int var6 = var1; var6 < var0.length; var6++) {
         if (var2 != 0 && var0[var6] == var2) {
            return TextRenderer.a(var4, var3, var6);
         }

         var6 = a(var0, var6, var4, var3);
      }

      return var2 == 0 ? TextRenderer.a(var4, var3, var0.length - 1) : null;
   }
}
