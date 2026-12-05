package ro.fr33styler.arcade.support.random;

import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class Randoms {
   private static final char[] ALPHANUMERIC_CHARS = new char[]{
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

   public static ThreadLocalRandom current() {
      return ThreadLocalRandom.current();
   }

   public static <T> T pickRandom(T[] objs) {
      return (T)(objs.length == 0 ? null : objs[current().nextInt(objs.length)]);
   }

   public static <T> T pickRandom(List<T> list) {
      return (T)(list.isEmpty() ? null : list.get(current().nextInt(list.size())));
   }

   public static void shuffle(Object[] objs) {
      for (int index = objs.length; index > 1; index--) {
         EngineUtils.swap(objs, index - 1, current().nextInt(index));
      }
   }

   public static String randomAlphanumeric(int index) {
      char[] chs = new char[index];

      for (int index2 = 0; index2 < chs.length; index2++) {
         chs[index2] = ALPHANUMERIC_CHARS[current().nextInt(ALPHANUMERIC_CHARS.length)];
      }

      return new String(chs);
   }
}
