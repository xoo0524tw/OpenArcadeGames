package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.engine.text.ConditionalText;
import ro.fr33styler.arcade.engine.text.LiteralText;
import ro.fr33styler.arcade.engine.text.Text;

import java.util.ArrayList;
import java.util.List;

public class TextParser {
   public static Text parse(String text) {
      return parseSegment(text.toCharArray(), 0, '\u0000').text();
   }

   public static List<Text> parseAll(String... texts) {
      ArrayList list = new ArrayList(texts.length);

      for (String text : texts) {
         list.add(parse(text));
      }

      return list;
   }

   private static TextParseResult parsePlaceholder(char[] chs, int index) {
      StringBuilder stringBuilder = new StringBuilder();

      for (int index2 = index; index2 < chs.length; index2++) {
         char ch = chs[index2];
         if (ch == ' ') {
            return null;
         }

         if (index != index2 && ch == TextSyntaxSettings.INSTANCE.getPlaceholderDelimiter()) {
            return new TextParseResult(new LiteralText(stringBuilder.toString()), index2);
         }

         stringBuilder.append(ch);
      }

      return null;
   }

   private static TextParseResult parseConditionBranches(StringBuilder stringBuilder, char[] chs, int index) {
      TextParseResult textParseResult = parseSegment(chs, index + 1, TextSyntaxSettings.INSTANCE.getConditionSeparator());
      if (textParseResult == null) {
         return null;
      }

      TextParseResult textParseResult2 = parseSegment(chs, textParseResult.position() + 1, TextSyntaxSettings.INSTANCE.getConditionEndDelimiter());
      return textParseResult2 == null ? null : new TextParseResult(new ConditionalText(stringBuilder.toString(), textParseResult.text(), textParseResult2.text()), textParseResult2.position());
   }

   private static TextParseResult parseCondition(char[] chs, int index) {
      StringBuilder stringBuilder = new StringBuilder();

      for (int index2 = index + 1; index2 < chs.length; index2++) {
         char ch = chs[index2];
         if (ch == TextSyntaxSettings.INSTANCE.getConditionPlaceholderDelimiter()) {
            return parseConditionBranches(stringBuilder, chs, index2);
         }

         stringBuilder.append(ch);
      }

      return null;
   }

   private static TextParseResult parseToken(char[] chs, int index) {
      char ch = chs[index];
      if (ch == TextSyntaxSettings.INSTANCE.getPlaceholderDelimiter()) {
         return parsePlaceholder(chs, index + 1);
      } else {
         return ch == TextSyntaxSettings.INSTANCE.getConditionStartDelimiter() ? parseCondition(chs, index) : null;
      }
   }

   private static int consumeChar(char[] chs, int index, StringBuilder stringBuilder, List<Text> list) {
      TextParseResult textParseResult = parseToken(chs, index);
      if (textParseResult == null) {
         stringBuilder.append(chs[index]);
         return index;
      } else {
         TextRenderer.flushLiteral(stringBuilder, list);
         list.add(textParseResult.text());
         return textParseResult.position();
      }
   }

   private static TextParseResult parseSegment(char[] chs, int index, char ch) {
      ArrayList list = new ArrayList();
      StringBuilder stringBuilder = new StringBuilder();

      for (int index2 = index; index2 < chs.length; index2++) {
         if (ch != 0 && chs[index2] == ch) {
            return TextRenderer.buildParseResult(stringBuilder, list, index2);
         }

         index2 = consumeChar(chs, index2, stringBuilder, list);
      }

      return ch == 0 ? TextRenderer.buildParseResult(stringBuilder, list, chs.length - 1) : null;
   }
}
