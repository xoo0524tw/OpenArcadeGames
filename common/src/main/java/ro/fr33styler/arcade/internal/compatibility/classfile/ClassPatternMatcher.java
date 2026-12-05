package ro.fr33styler.arcade.internal.compatibility.classfile;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.function.Predicate;

public class ClassPatternMatcher {
   public static boolean hasMatchingMethod(Class<?> clazz, Predicate<Method> predicate) {
      for (Method method : clazz.getDeclaredMethods()) {
         if (predicate.test(method)) {
            return true;
         }
      }

      return false;
   }

   public static boolean containsByteSequence(InputStream inputStream, int[] indexs) {
      try {
         int index = 0;

         int index2;
         while ((index2 = inputStream.read()) != -1) {
            if (index >= indexs.length - 1) {
               return true;
            }

            if (indexs[index] == index2) {
               index++;
            } else {
               index = 0;
            }
         }

         return false;
      } catch (IOException ex) {
         ex.printStackTrace();
         return true;
      }
   }
}
