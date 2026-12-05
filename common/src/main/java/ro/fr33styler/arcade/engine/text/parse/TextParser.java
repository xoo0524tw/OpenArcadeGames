package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.engine.text.ConditionalText;
import ro.fr33styler.arcade.engine.text.LiteralText;
import ro.fr33styler.arcade.engine.text.Text;

import java.util.ArrayList;
import java.util.List;

public class TextParser {
   public static Text a(String text) {
      return a(text.toCharArray(), 0, '\u0000').text();
   }

   public static List<Text> a(String... texts) {
      ArrayList list = new ArrayList(texts.length);

      for (String text : texts) {
         list.add(a(text));
      }

      return list;
   }

   private static TextParseResult a(char[] chs, int index) {
      StringBuilder stringBuilder = new StringBuilder();

      for (int index2 = index; index2 < chs.length; index2++) {
         char ch = chs[index2];
         if (ch == ' ') {
            return null;
         }

         if (index != index2 && ch == TextSyntaxSettings.a.getPlaceholderDelimiter()) {
            return new TextParseResult(new LiteralText(stringBuilder.toString()), index2);
         }

         stringBuilder.append(ch);
      }

      return null;
   }

   private static TextParseResult a(StringBuilder stringBuilder, char[] chs, int index) {
      TextParseResult textParseResult = a(chs, index + 1, TextSyntaxSettings.a.getConditionSeparator());
      if (textParseResult == null) {
         return null;
      }

      TextParseResult textParseResult2 = a(chs, textParseResult.position() + 1, TextSyntaxSettings.a.getConditionEndDelimiter());
      return textParseResult2 == null ? null : new TextParseResult(new ConditionalText(stringBuilder.toString(), textParseResult.text(), textParseResult2.text()), textParseResult2.position());
   }

   private static TextParseResult b(char[] chs, int index) {
      StringBuilder stringBuilder = new StringBuilder();

      for (int index2 = index + 1; index2 < chs.length; index2++) {
         char ch = chs[index2];
         if (ch == TextSyntaxSettings.a.getConditionPlaceholderDelimiter()) {
            return a(stringBuilder, chs, index2);
         }

         stringBuilder.append(ch);
      }

      return null;
   }

   private static TextParseResult c(char[] chs, int index) {
      char ch = chs[index];
      if (ch == TextSyntaxSettings.a.getPlaceholderDelimiter()) {
         return a(chs, index + 1);
      } else {
         return ch == TextSyntaxSettings.a.getConditionStartDelimiter() ? b(chs, index) : null;
      }
   }

   private static int a(char[] chs, int index, StringBuilder stringBuilder, List<Text> list) {
      TextParseResult textParseResult = c(chs, index);
      if (textParseResult == null) {
         stringBuilder.append(chs[index]);
         return index;
      } else {
         TextRenderer.a(stringBuilder, list);
         list.add(textParseResult.text());
         return textParseResult.position();
      }
   }

   private static TextParseResult a(char[] chs, int index, char ch) {
      ArrayList list = new ArrayList();
      StringBuilder stringBuilder = new StringBuilder();

      for (int index2 = index; index2 < chs.length; index2++) {
         if (ch != 0 && chs[index2] == ch) {
            return TextRenderer.a(stringBuilder, list, index2);
         }

         index2 = a(chs, index2, stringBuilder, list);
      }

      return ch == 0 ? TextRenderer.a(stringBuilder, list, chs.length - 1) : null;
   }
}
