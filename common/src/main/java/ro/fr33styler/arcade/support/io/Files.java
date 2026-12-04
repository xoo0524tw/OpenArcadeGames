package ro.fr33styler.arcade.support.io;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.stream.Stream;

public final class Files {
   public static void a(File var0, Consumer<File> var1) {
      File[] var2 = var0.listFiles();
      if (var2 != null) {
         for (File var6 : var2) {
            var1.accept(var6);
         }
      }
   }

   public static void a(File var0, File var1) {
      String var2 = var1.getPath();
      String var3 = var0.getPath();

      try (Stream<Path> var4 = java.nio.file.Files.walk(var0.toPath())) {
         var4.forEach(var2x -> {
            try {
               java.nio.file.Files.copy(var2x, Paths.get(var2, var2x.toString().substring(var3.length())));
            } catch (IOException var4x) {
            }
         });
      } catch (IOException var9) {
      }
   }

   public static void a(File var0) {
      try (Stream<Path> var1 = java.nio.file.Files.walk(var0.toPath())) {
         var1.sorted(Comparator.reverseOrder()).forEach(var0x -> var0x.toFile().delete());
      } catch (IOException var6) {
      }
   }
}
