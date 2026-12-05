package ro.fr33styler.arcade.internal.compatibility.marker;

import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class RemoteMarkerRegistry {
   private static boolean a;
   private static Set<String> set;

   public static Set<String> getSet() {
      return set;
   }

   private static Set<String> a(InputStream inputStream) {
      HashSet set2 = new HashSet();
      Scanner scanner = new Scanner(inputStream);

      while (scanner.hasNextLine()) {
         set2.add(scanner.nextLine());
      }

      scanner.close();
      return set2;
   }

   private static void b(String text, String text2, String text3) {
      InputStream inputStream = EngineUtils.a(text, text2, text3, 5000);
      if (inputStream != null) {
         set = a(inputStream);
      }
   }

   public static void a(String text, String text2, String text3) {
      if (!a) {
         a = true;
         CompletableFuture.runAsync(() -> b(text, text2, text3));
      }
   }
}
