package ro.fr33styler.arcade.integration.world.advancedslimepaper;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.support.io.Files;

import com.infernalsuite.asp.api.AdvancedSlimePaperAPI;
import com.infernalsuite.asp.api.exceptions.SlimeException;
import com.infernalsuite.asp.api.world.SlimeWorld;
import com.infernalsuite.asp.api.world.properties.SlimePropertyMap;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.World;

public class AdvancedSlimeWorldProvider implements WorldProvider {
   private final AdvancedSlimeTemplateLoader advancedSlimeTemplateLoader;
   private final AbstractGameManager manager;
   private final AdvancedSlimePaperAPI slimeApi = AdvancedSlimePaperAPI.instance();

   public AdvancedSlimeWorldProvider(AbstractGameManager manager2) {
      this.manager = manager2;
      this.advancedSlimeTemplateLoader = new AdvancedSlimeTemplateLoader(manager2);
   }

   public <M extends BaseGameMap> World createWorld(GameTemplate<M> gameTemplate, String text) {
      if (gameTemplate.getWorldData() == null) {
         return null;
      }

      try {
         SlimeWorld slimeWorld = re$readWorld(this.slimeApi, this.advancedSlimeTemplateLoader, gameTemplate.getId(), true, new SlimePropertyMap());
         return this.slimeApi.loadWorld(slimeWorld.clone(text), true).getBukkitWorld();
      } catch (IOException | SlimeException ex) {
         this.manager.getLogger().sendWarn("Failed assigning template: " + gameTemplate.getId());
         return null;
      }
   }

   private static SlimeWorld re$readWorld(
      AdvancedSlimePaperAPI advancedSlimePaperAPI,
      com.infernalsuite.asp.api.loaders.SlimeLoader slimeLoader,
      String text,
      boolean flag,
      SlimePropertyMap slimePropertyMap
   ) throws IOException {
      return advancedSlimePaperAPI.readWorld(slimeLoader, text, flag, slimePropertyMap);
   }

   public void saveTemplate(GameTemplate<?> gameTemplate) {
      World world = gameTemplate.getMap().getLobby().getWorld();
      if (world != null) {
         CompletableFuture.runAsync(() -> {
            File file = new File(this.manager.getEngine().getDataFolder(), "temp");
            file.mkdirs();

            try {
               File file2 = new File(Bukkit.getWorldContainer(), world.getName());
               File file3 = new File(file2, "region");
               if (file3.exists() && file3.isDirectory()) {
                  Files.copyDirectory(file3, new File(file, "region"));
               } else {
                  Path path = Path.of("dimensions", "minecraft", "overworld", "region");
                  Files.copyDirectory(new File(file2, path.toString()), new File(file, "region"));
               }

               this.slimeApi.saveWorld(this.slimeApi.readVanillaWorld(file, gameTemplate.getId(), this.advancedSlimeTemplateLoader));
            } catch (Exception ex) {
               this.manager.getSessions().unregisterTemplate(gameTemplate.getId());
               this.manager.getLogger().sendWarn("Failed saving the template: " + ex.getMessage(), ex);
            } finally {
               Files.deleteDirectory(file);
            }
         });
      }
   }
}
