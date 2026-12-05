package ro.fr33styler.arcade.engine.world.storage;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.support.io.Files;

import java.io.File;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;

public class GameMapStorage<M extends BaseGameMap> {
   private final File file;
   private final ConfigManager configManager;
   private final Supplier<M> mapFactory;

   public GameMapStorage(ConfigManager configManager2, File file2, Supplier<M> supplier) {
      this.configManager = configManager2;
      this.file = new File(file2, "maps");
      this.file.mkdirs();
      this.mapFactory = supplier;
   }

   public M load(File file2) {
      if (file2.isFile() && file2.getName().endsWith(".yml")) {
         try {
            M baseGameMap = this.mapFactory.get();
            this.re$load(baseGameMap, file2);
            return (M)baseGameMap;
         } catch (InvalidConfigException ex) {
            this.configManager.getLogger().sendError(ex.getMessage());
         }
      }

      return null;
   }

   private void re$load(ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration, File file)
         throws InvalidConfigException {
      this.configManager.load(configuration, file);
   }

   public void save(M baseGameMap) {
      this.configManager.trySave(baseGameMap, new File(this.file, baseGameMap.getId() + ".yml"));
   }

   public void delete(String text) {
      new File(this.file, text + ".yml").delete();
   }

   public void loadAll(Consumer<M> consumer) {
      Files.forEachChild(this.file, file2 -> {
         M baseGameMap = this.load(file2);
         if (baseGameMap != null) {
            consumer.accept(baseGameMap);
         }
      });
   }
}
