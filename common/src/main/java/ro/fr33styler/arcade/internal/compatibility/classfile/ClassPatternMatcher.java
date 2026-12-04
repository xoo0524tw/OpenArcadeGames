package ro.fr33styler.arcade.internal.compatibility.classfile;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.function.Predicate;

public class ClassPatternMatcher {
   public static boolean a(Class<?> var0, Predicate<Method> var1) {
      for (Method var5 : var0.getDeclaredMethods()) {
         if (var1.test(var5)) {
            return true;
         }
      }

      return false;
   }

   public static boolean a(InputStream var0, int[] var1) {
      try {
         int var2 = 0;

         int var3;
         while ((var3 = var0.read()) != -1) {
            if (var2 >= var1.length - 1) {
               return true;
            }

            if (var1[var2] == var3) {
               var2++;
            } else {
               var2 = 0;
            }
         }

         return false;
      } catch (IOException var4) {
         var4.printStackTrace();
         return true;
      }
   }
}
