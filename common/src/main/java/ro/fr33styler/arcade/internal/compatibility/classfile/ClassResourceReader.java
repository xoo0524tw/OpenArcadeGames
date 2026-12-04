package ro.fr33styler.arcade.internal.compatibility.classfile;

import java.io.IOException;
import java.io.InputStream;

public class ClassResourceReader {
   public static String a(Class<?> var0) {
      return var0.getCanonicalName().replace('.', '/') + ".class";
   }

   public static int a(InputStream var0) {
      try {
         return b(var0);
      } catch (IOException var2) {
         var2.printStackTrace();
         return -1;
      }
   }

   private static int b(InputStream var0) throws IOException {
      int var1 = 0;
      boolean var2 = false;

      int var3;
      while ((var3 = var0.read()) != -1) {
         if (var3 == 45) {
            var2 = true;
         } else {
            if (!Character.isDigit(var3)) {
               break;
            }

            var1 *= 10;
            var1 += Character.getNumericValue(var3);
         }
      }

      return var2 ? -var1 : var1;
   }
}
