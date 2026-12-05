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
   private final File file;
   private final ConfigManager configManager;
   private final Supplier<M> mapFactory;

   public GameTemplateStorage(ConfigManager configManager2, File file2, Supplier<M> supplier) {
      this.configManager = configManager2;
      this.file = new File(file2, "templates");
      this.file.mkdirs();
      this.mapFactory = supplier;
   }

   public GameTemplate<M> load(File file2) {
      String text = file2.getName();
      if (file2.isFile() && text.endsWith(".template")) {
         try (FileInputStream var3 = new FileInputStream(file2)) {
            BaseGameMap baseGameMap = this.mapFactory.get();
            baseGameMap.setId(text.substring(0, text.length() - ".template".length()));
            GameTemplate gameTemplate = new GameTemplate(baseGameMap.getId(), baseGameMap);
            SharedCompression.deserializeTemplate(this.configManager, var3.readAllBytes(), gameTemplate);
            return gameTemplate;
         } catch (IOException ex) {
            this.configManager.getLogger().sendError(ex.getMessage());
         }
      }

      return null;
   }

   public void save(GameTemplate<? extends BaseGameMap> gameTemplate) {
      File file2 = new File(this.file, gameTemplate.getId() + ".template");

      try (FileOutputStream var3 = new FileOutputStream(file2)) {
         var3.write(SharedCompression.serializeTemplate(this.configManager, gameTemplate));
      } catch (IOException ex) {
         ex.printStackTrace();
      }
   }

   public void loadAll(Consumer<GameTemplate<M>> consumer) {
      Files.forEachChild(this.file, file2 -> {
         GameTemplate gameTemplate = this.load(file2);
         if (gameTemplate != null) {
            consumer.accept(gameTemplate);
         }
      });
   }
}
