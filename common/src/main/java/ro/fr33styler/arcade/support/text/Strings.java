package ro.fr33styler.arcade.support.text;

import com.google.common.math.IntMath;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.function.Function;
import org.apache.commons.lang.Validate;
import org.bukkit.ChatColor;

public final class Strings {
   public static final String a = "▬".repeat(70);
   private static final NavigableMap<Integer, String> b = new TreeMap<>(
      Map.ofEntries(
         Map.entry(1000, "M"),
         Map.entry(900, "CM"),
         Map.entry(500, "D"),
         Map.entry(400, "CD"),
         Map.entry(100, "C"),
         Map.entry(90, "XC"),
         Map.entry(50, "L"),
         Map.entry(40, "XL"),
         Map.entry(10, "X"),
         Map.entry(9, "IX"),
         Map.entry(5, "V"),
         Map.entry(4, "IV"),
         Map.entry(1, "I")
      )
   );

   public static String a(String text) {
      return text.isEmpty() ? text : d(ChatColor.translateAlternateColorCodes('&', text));
   }

   public static List<String> a(String... texts) {
      ArrayList list = new ArrayList(texts.length);

      for (String text : texts) {
         list.add(a(text));
      }

      return list;
   }

   public static String b(String text) {
      return new String(Base64.getDecoder().decode(text.getBytes()));
   }

   public static boolean a(String text, String text2, boolean flag) {
      return text.regionMatches(flag, 0, text2, 0, text2.length());
   }

   public static String a(int index, int index2) {
      String text = String.valueOf(index);
      char[] chs = new char[text.length() + 2];
      chs[0] = 167;
      chs[1] = a((double)index / index2);
      text.getChars(0, text.length(), chs, 2);
      return new String(chs);
   }

   public static char a(double doubleVal) {
      return (char)(doubleVal > 0.66 ? 'a' : (doubleVal > 0.33 ? 'e' : 'c'));
   }

   public static String b(int index, int index2) {
      String text = Integer.toString(index);
      int index3 = index < 0 ? 1 : 0;
      int index4 = (text.length() - index3 - 1) / index2;
      int index5 = text.length() - index4 * index2;
      char[] chs = new char[text.length() + index4];
      text.getChars(0, index5, chs, 0);

      for (int index6 = index5; index5 < text.length(); index6 += index2) {
         chs[index6++] = ',';
         text.getChars(index5, index5 += index2, chs, index6);
      }

      return new String(chs);
   }

   public static String a(double doubleVal, int index) {
      Validate.isTrue(index > 0, "The precision must be 1 or higher!");
      int index2 = (int)doubleVal;
      int index3 = IntMath.pow(10, index);
      int index4 = Math.abs((int)(doubleVal * index3) % index3);
      return index2 + "." + index4;
   }

   public static String a(char ch, int index, double doubleVal) {
      return a(ch, 'a', 'c', index, doubleVal);
   }

   public static String a(char ch, char ch2, char ch3, int index, double doubleVal) {
      Validate.isTrue(index > 1, "The barLength must be 2 or higher!");
      Validate.isTrue(doubleVal >= 0.0 && doubleVal <= 1.0, "The percentage must be between 0.0 and 1.0");
      char[] chs = new char[index + 4];
      Arrays.fill(chs, ch);
      chs[0] = 167;
      chs[1] = ch2;
      int index2 = (int)(index * doubleVal + 2.0);
      chs[index2] = 167;
      chs[index2 + 1] = ch3;
      return new String(chs);
   }

   public static String a(int index) {
      int index2 = index / 3600;
      int index3 = index % 3600 / 60;
      index %= 60;
      char[] chs = new char[]{'0', '0', ':', '0', '0', ':', '0', '0'};
      a(chs, 3, index3);
      a(chs, 6, index);
      if (index2 > 0) {
         a(chs, 0, index2 % 24);
         return new String(chs, 0, 8);
      } else {
         return new String(chs, 3, 5);
      }
   }

   private static void a(char[] chs, int index, int index2) {
      if (index2 > 9) {
         chs[index] = Character.forDigit(index2 / 10, 10);
      }

      chs[index + 1] = Character.forDigit(index2 % 10, 10);
   }

   public static String c(String text) {
      if (text.isEmpty()) {
         return text;
      }

      StringBuilder stringBuilder = new StringBuilder();

      for (int index = 0; index < text.length(); index++) {
         char ch = text.charAt(index);
         if (ch == 167 && index + 14 <= text.length() && text.charAt(index + 1) == 'x') {
            stringBuilder.append('#');

            for (int index2 = 2; index2 < 14; index2++) {
               char ch2 = text.charAt(index + index2);
               if (index2 % 2 != 0 || ch2 != 167) {
                  if (Character.digit(ch2, 16) == -1) {
                     stringBuilder.setLength(stringBuilder.length() - index2 >> 1);
                     stringBuilder.append(ch);
                     break;
                  }

                  stringBuilder.append(Character.toUpperCase(ch2));
                  if (index2 == 13) {
                     index += index2;
                  }
               }
            }
         } else {
            stringBuilder.append(ch);
         }
      }

      return stringBuilder.toString();
   }

   public static String d(String text) {
      if (text.isEmpty()) {
         return text;
      }

      StringBuilder stringBuilder = new StringBuilder();

      for (int index = 0; index < text.length(); index++) {
         char ch = text.charAt(index);
         if (ch == '#' && index + 7 <= text.length()) {
            if (index > 0 && text.charAt(index - 1) == '&') {
               stringBuilder.setCharAt(stringBuilder.length() - 1, '§');
            } else {
               stringBuilder.append('§');
            }

            stringBuilder.append('x');

            for (int index2 = 1; index2 < 7; index2++) {
               char ch2 = Character.toLowerCase(text.charAt(index + index2));
               if (Character.digit(ch2, 16) == -1) {
                  stringBuilder.setLength(stringBuilder.length() - index2 * 2);
                  if (index > 0 && text.charAt(index - 1) == '&') {
                     stringBuilder.append('&');
                  }

                  stringBuilder.append(ch);
                  break;
               }

               stringBuilder.append('§');
               stringBuilder.append(ch2);
               if (index2 == 6) {
                  index += index2;
               }
            }
         } else {
            stringBuilder.append(ch);
         }
      }

      return stringBuilder.toString();
   }

   public static <S> String a(CharSequence charSequence, Iterable<S> iterable, Function<S, CharSequence> function) {
      return a(charSequence, charSequence, iterable, function);
   }

   public static <S> String a(CharSequence charSequence, CharSequence charSequence2, Iterable<S> iterable, Function<S, CharSequence> function) {
      StringBuilder stringBuilder = new StringBuilder();
      Iterator<S> iterator = iterable.iterator();

      while (iterator.hasNext()) {
         S obj = iterator.next();
         if (!stringBuilder.isEmpty()) {
            stringBuilder.append(iterator.hasNext() ? charSequence : charSequence2);
         }

         stringBuilder.append((CharSequence)function.apply(obj));
      }

      return stringBuilder.toString();
   }
}
