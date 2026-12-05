package ro.fr33styler.arcade.internal.compatibility.classfile;

import java.io.IOException;
import java.io.InputStream;

public class ClassResourceReader {
   public static String a(Class<?> clazz) {
      return clazz.getCanonicalName().replace('.', '/') + ".class";
   }

   public static int a(InputStream inputStream) {
      try {
         return b(inputStream);
      } catch (IOException ex) {
         ex.printStackTrace();
         return -1;
      }
   }

   private static int b(InputStream inputStream) throws IOException {
      int index = 0;
      boolean flag = false;

      int index2;
      while ((index2 = inputStream.read()) != -1) {
         if (index2 == 45) {
            flag = true;
         } else {
            if (!Character.isDigit(index2)) {
               break;
            }

            index *= 10;
            index += Character.getNumericValue(index2);
         }
      }

      return flag ? -index : index;
   }
}
