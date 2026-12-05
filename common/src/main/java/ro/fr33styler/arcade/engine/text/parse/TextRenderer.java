package ro.fr33styler.arcade.engine.text.parse;

import ro.fr33styler.arcade.engine.text.CompositeText;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.VariableText;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;

public final class TextRenderer {
   public static final Text text = new VariableText("");

   public static List<String> render(List<Text> list, Context context) {
      ArrayList list2 = new ArrayList(list.size());
      renderInto(list2, list, context);
      return list2;
   }

   public static void renderInto(List<String> list, List<Text> list2, Context context) {
      for (Text text2 : list2) {
         String text3 = text2.render(context);
         if (!text3.isEmpty()) {
            list.add(text3);
         }
      }
   }

   static void flushLiteral(StringBuilder stringBuilder, List<Text> list) {
      if (!stringBuilder.isEmpty()) {
         list.add(new VariableText(stringBuilder.toString()));
         stringBuilder.setLength(0);
      }
   }

   static TextParseResult buildParseResult(StringBuilder stringBuilder, List<Text> list, int index) {
      flushLiteral(stringBuilder, list);
      Object obj = text;
      if (list.size() == 1) {
         obj = (Text)list.get(0);
      } else if (list.size() > 1) {
         obj = new CompositeText(list.toArray(new Text[list.size()]));
      }

      return new TextParseResult((Text)obj, index);
   }
}
