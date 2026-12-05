package ro.fr33styler.arcade.internal.compatibility.marker;

import ro.fr33styler.arcade.internal.compatibility.classfile.ClassPatternMatcher;

public class MethodSuffixProbe {
   private static boolean a;
   private static boolean b;

   public static boolean a(Class<?> clazz) {
      if (!b) {
         b = true;
         a = ClassPatternMatcher.a(clazz, method -> method.getName().endsWith("g0"));
      }

      return a;
   }
}
