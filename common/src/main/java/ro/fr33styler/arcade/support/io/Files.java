package ro.fr33styler.arcade.support.io;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.stream.Stream;

public final class Files {
   public static void forEachChild(File file, Consumer<File> consumer) {
      File[] files = file.listFiles();
      if (files != null) {
         for (File file2 : files) {
            consumer.accept(file2);
         }
      }
   }

   public static void copyDirectory(File file, File file2) {
      String text = file2.getPath();
      String text2 = file.getPath();

      try (Stream<Path> var4 = java.nio.file.Files.walk(file.toPath())) {
         var4.forEach(path -> {
            try {
               java.nio.file.Files.copy(path, Paths.get(text, path.toString().substring(text2.length())));
            } catch (IOException ex) {
            }
         });
      } catch (IOException ex2) {
      }
   }

   public static void deleteDirectory(File file) {
      try (Stream<Path> var1 = java.nio.file.Files.walk(file.toPath())) {
         var1.sorted(Comparator.reverseOrder()).forEach(path -> path.toFile().delete());
      } catch (IOException ex) {
      }
   }
}
