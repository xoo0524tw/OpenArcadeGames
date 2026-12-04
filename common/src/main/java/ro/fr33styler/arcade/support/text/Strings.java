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

   public static String a(String var0) {
      return var0.isEmpty() ? var0 : d(ChatColor.translateAlternateColorCodes('&', var0));
   }

   public static List<String> a(String... var0) {
      ArrayList var1 = new ArrayList(var0.length);

      for (String var5 : var0) {
         var1.add(a(var5));
      }

      return var1;
   }

   public static String b(String var0) {
      return new String(Base64.getDecoder().decode(var0.getBytes()));
   }

   public static boolean a(String var0, String var1, boolean var2) {
      return var0.regionMatches(var2, 0, var1, 0, var1.length());
   }

   public static String a(int var0, int var1) {
      String var2 = String.valueOf(var0);
      char[] var3 = new char[var2.length() + 2];
      var3[0] = 167;
      var3[1] = a((double)var0 / var1);
      var2.getChars(0, var2.length(), var3, 2);
      return new String(var3);
   }

   public static char a(double var0) {
      return (char)(var0 > 0.66 ? 'a' : (var0 > 0.33 ? 'e' : 'c'));
   }

   public static String b(int var0, int var1) {
      String var2 = Integer.toString(var0);
      int var3 = var0 < 0 ? 1 : 0;
      int var4 = (var2.length() - var3 - 1) / var1;
      int var5 = var2.length() - var4 * var1;
      char[] var6 = new char[var2.length() + var4];
      var2.getChars(0, var5, var6, 0);

      for (int var7 = var5; var5 < var2.length(); var7 += var1) {
         var6[var7++] = ',';
         var2.getChars(var5, var5 += var1, var6, var7);
      }

      return new String(var6);
   }

   public static String a(double var0, int var2) {
      Validate.isTrue(var2 > 0, "The precision must be 1 or higher!");
      int var3 = (int)var0;
      int var4 = IntMath.pow(10, var2);
      int var5 = Math.abs((int)(var0 * var4) % var4);
      return var3 + "." + var5;
   }

   public static String a(char var0, int var1, double var2) {
      return a(var0, 'a', 'c', var1, var2);
   }

   public static String a(char var0, char var1, char var2, int var3, double var4) {
      Validate.isTrue(var3 > 1, "The barLength must be 2 or higher!");
      Validate.isTrue(var4 >= 0.0 && var4 <= 1.0, "The percentage must be between 0.0 and 1.0");
      char[] var6 = new char[var3 + 4];
      Arrays.fill(var6, var0);
      var6[0] = 167;
      var6[1] = var1;
      int var7 = (int)(var3 * var4 + 2.0);
      var6[var7] = 167;
      var6[var7 + 1] = var2;
      return new String(var6);
   }

   public static String a(int var0) {
      int var1 = var0 / 3600;
      int var2 = var0 % 3600 / 60;
      var0 %= 60;
      char[] var3 = new char[]{'0', '0', ':', '0', '0', ':', '0', '0'};
      a(var3, 3, var2);
      a(var3, 6, var0);
      if (var1 > 0) {
         a(var3, 0, var1 % 24);
         return new String(var3, 0, 8);
      } else {
         return new String(var3, 3, 5);
      }
   }

   private static void a(char[] var0, int var1, int var2) {
      if (var2 > 9) {
         var0[var1] = Character.forDigit(var2 / 10, 10);
      }

      var0[var1 + 1] = Character.forDigit(var2 % 10, 10);
   }

   public static String c(String var0) {
      if (var0.isEmpty()) {
         return var0;
      }

      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == 167 && var2 + 14 <= var0.length() && var0.charAt(var2 + 1) == 'x') {
            var1.append('#');

            for (int var4 = 2; var4 < 14; var4++) {
               char var5 = var0.charAt(var2 + var4);
               if (var4 % 2 != 0 || var5 != 167) {
                  if (Character.digit(var5, 16) == -1) {
                     var1.setLength(var1.length() - var4 >> 1);
                     var1.append(var3);
                     break;
                  }

                  var1.append(Character.toUpperCase(var5));
                  if (var4 == 13) {
                     var2 += var4;
                  }
               }
            }
         } else {
            var1.append(var3);
         }
      }

      return var1.toString();
   }

   public static String d(String var0) {
      if (var0.isEmpty()) {
         return var0;
      }

      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == '#' && var2 + 7 <= var0.length()) {
            if (var2 > 0 && var0.charAt(var2 - 1) == '&') {
               var1.setCharAt(var1.length() - 1, '§');
            } else {
               var1.append('§');
            }

            var1.append('x');

            for (int var4 = 1; var4 < 7; var4++) {
               char var5 = Character.toLowerCase(var0.charAt(var2 + var4));
               if (Character.digit(var5, 16) == -1) {
                  var1.setLength(var1.length() - var4 * 2);
                  if (var2 > 0 && var0.charAt(var2 - 1) == '&') {
                     var1.append('&');
                  }

                  var1.append(var3);
                  break;
               }

               var1.append('§');
               var1.append(var5);
               if (var4 == 6) {
                  var2 += var4;
               }
            }
         } else {
            var1.append(var3);
         }
      }

      return var1.toString();
   }

   public static <S> String a(CharSequence var0, Iterable<S> var1, Function<S, CharSequence> var2) {
      return a(var0, var0, var1, var2);
   }

   public static <S> String a(CharSequence var0, CharSequence var1, Iterable<S> var2, Function<S, CharSequence> var3) {
      StringBuilder var4 = new StringBuilder();
      Iterator<S> var5 = var2.iterator();

      while (var5.hasNext()) {
         S var6 = var5.next();
         if (!var4.isEmpty()) {
            var4.append(var5.hasNext() ? var0 : var1);
         }

         var4.append((CharSequence)var3.apply(var6));
      }

      return var4.toString();
   }
}
