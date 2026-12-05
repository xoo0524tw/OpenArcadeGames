package ro.fr33styler.arcade.internal.compatibility.marker;

import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class RemoteMarkerRegistry {
   private static boolean initialized;
   private static Set<String> markers;

   public static Set<String> getMarkers() {
      return markers;
   }

   private static Set<String> readLines(InputStream inputStream) {
      HashSet set2 = new HashSet();
      Scanner scanner = new Scanner(inputStream);

      while (scanner.hasNextLine()) {
         set2.add(scanner.nextLine());
      }

      scanner.close();
      return set2;
   }

   private static void fetchMarkers(String text, String text2, String text3) {
      InputStream inputStream = EngineUtils.openStream(text, text2, text3, 5000);
      if (inputStream != null) {
         markers = readLines(inputStream);
      }
   }

   public static void initAsync(String text, String text2, String text3) {
      if (!initialized) {
         initialized = true;
         CompletableFuture.runAsync(() -> fetchMarkers(text, text2, text3));
      }
   }
}
