package ro.fr33styler.arcade.internal.compatibility.marker;

import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class RemoteMarkerRegistry {
   private static boolean a;
   private static Set<String> b;

   public static Set<String> a() {
      return b;
   }

   private static Set<String> a(InputStream var0) {
      HashSet var1 = new HashSet();
      Scanner var2 = new Scanner(var0);

      while (var2.hasNextLine()) {
         var1.add(var2.nextLine());
      }

      var2.close();
      return var1;
   }

   private static void b(String var0, String var1, String var2) {
      InputStream var3 = EngineUtils.a(var0, var1, var2, 5000);
      if (var3 != null) {
         b = a(var3);
      }
   }

   public static void a(String var0, String var1, String var2) {
      if (!a) {
         a = true;
         CompletableFuture.runAsync(() -> b(var0, var1, var2));
      }
   }
}
