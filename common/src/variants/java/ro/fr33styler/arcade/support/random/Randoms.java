package ro.fr33styler.arcade.support.random;

import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class Randoms {
   private static final char[] a = new char[]{
      'A',
      'B',
      'C',
      'D',
      'E',
      'F',
      'G',
      'H',
      'I',
      'J',
      'K',
      'L',
      'M',
      'N',
      'O',
      'P',
      'Q',
      'R',
      'S',
      'T',
      'U',
      'V',
      'W',
      'X',
      'Y',
      'Z',
      'a',
      'b',
      'c',
      'd',
      'e',
      'f',
      'g',
      'h',
      'i',
      'j',
      'k',
      'l',
      'm',
      'n',
      'o',
      'p',
      'q',
      'r',
      's',
      't',
      'u',
      'v',
      'w',
      'x',
      'y',
      'z',
      '1',
      '2',
      '3',
      '4',
      '5',
      '6',
      '7',
      '8',
      '9',
      '0'
   };

   public static ThreadLocalRandom a() {
      return ThreadLocalRandom.current();
   }

   public static <T> T a(T[] var0) {
      return (T)(var0.length == 0 ? null : var0[a().nextInt(var0.length)]);
   }

   public static <T> T a(List<T> var0) {
      return (T)(var0.isEmpty() ? null : var0.get(a().nextInt(var0.size())));
   }

   public static void b(Object[] var0) {
      for (int var1 = var0.length; var1 > 1; var1--) {
         EngineUtils.a(var0, var1 - 1, a().nextInt(var1));
      }
   }

   public static String a(int var0) {
      char[] var1 = new char[var0];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = a[a().nextInt(a.length)];
      }

      return new String(var1);
   }
}
