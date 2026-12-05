package ro.fr33styler.arcade.internal.compatibility.marker;

import ro.fr33styler.arcade.internal.compatibility.classfile.ClassPatternMatcher;

public class MethodSuffixProbe {
   private static boolean detected;
   private static boolean checked;

   public static boolean hasTargetMethodSuffix(Class<?> clazz) {
      if (!checked) {
         checked = true;
         detected = ClassPatternMatcher.hasMatchingMethod(clazz, method -> method.getName().endsWith("g0"));
      }

      return detected;
   }
}
