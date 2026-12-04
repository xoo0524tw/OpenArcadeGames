package ro.fr33styler.arcade.engine.world.template.storage;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.internal.codec.SharedCompression;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class GameTemplateStorage<M extends BaseGameMap> {
   private final File a;
   private final ConfigManager b;
   private final Supplier<M> c;

   public GameTemplateStorage(ConfigManager var1, File var2, Supplier<M> var3) {
      this.b = var1;
      this.a = new File(var2, "templates");
      this.a.mkdirs();
      this.c = var3;
   }

   public GameTemplate<M> a(File var1) {
      String var2 = var1.getName();
      if (var1.isFile() && var2.endsWith(".template")) {
         try (FileInputStream var3 = new FileInputStream(var1)) {
            BaseGameMap var4 = this.c.get();
            var4.a(var2.substring(0, var2.length() - ".template".length()));
            GameTemplate var5 = new GameTemplate(var4.getId(), var4);
            SharedCompression.a(this.b, var3.readAllBytes(), var5);
            return var5;
         } catch (IOException var9) {
            this.b.getLogger().sendError(var9.getMessage());
         }
      }

      return null;
   }

   public void a(GameTemplate<? extends BaseGameMap> var1) {
      File var2 = new File(this.a, var1.a() + ".template");

      try (FileOutputStream var3 = new FileOutputStream(var2)) {
         var3.write(SharedCompression.a(this.b, var1));
      } catch (IOException var8) {
         var8.printStackTrace();
      }
   }

   public void a(Consumer<GameTemplate<M>> var1) {
      Files.a(this.a, var2 -> {
         GameTemplate var3 = this.a(var2);
         if (var3 != null) {
            var1.accept(var3);
         }
      });
   }
}
