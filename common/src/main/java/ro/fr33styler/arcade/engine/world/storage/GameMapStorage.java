package ro.fr33styler.arcade.engine.world.storage;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;

public class GameMapStorage<M extends BaseGameMap> {
   private final File a;
   private final ConfigManager b;
   private final Supplier<M> c;

   public GameMapStorage(ConfigManager var1, File var2, Supplier<M> var3) {
      this.b = var1;
      this.a = new File(var2, "maps");
      this.a.mkdirs();
      this.c = var3;
   }

   public M a(File var1) {
      if (var1.isFile() && var1.getName().endsWith(".yml")) {
         try {
            M var2 = this.c.get();
            this.re$load(var2, var1);
            return (M)var2;
         } catch (InvalidConfigException var3) {
            this.b.getLogger().sendError(var3.getMessage());
         }
      }

      return null;
   }

   private void re$load(ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration, File file)
         throws InvalidConfigException {
      this.b.load(configuration, file);
   }

   public void a(M var1) {
      this.b.trySave(var1, new File(this.a, var1.getId() + ".yml"));
   }

   public void a(String var1) {
      new File(this.a, var1 + ".yml").delete();
   }

   public void a(Consumer<M> var1) {
      Files.a(this.a, var2 -> {
         M var3 = this.a(var2);
         if (var3 != null) {
            var1.accept(var3);
         }
      });
   }
}
