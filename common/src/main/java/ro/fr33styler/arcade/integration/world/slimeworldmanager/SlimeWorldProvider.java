package ro.fr33styler.arcade.integration.world.slimeworldmanager;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.support.io.Files;

import com.grinderwolf.swm.api.SlimePlugin;
import com.grinderwolf.swm.api.world.SlimeWorld;
import com.grinderwolf.swm.api.world.properties.SlimePropertyMap;
import java.io.File;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.World;

public class SlimeWorldProvider implements WorldProvider {
   private final SlimeTemplateLoader slimeTemplateLoader;
   private final AbstractGameManager b;
   private final SlimePlugin c;

   public SlimeWorldProvider(AbstractGameManager abstractGameManager) {
      this.b = abstractGameManager;
      this.slimeTemplateLoader = new SlimeTemplateLoader(abstractGameManager);
      this.c = (SlimePlugin)Bukkit.getPluginManager().getPlugin("SlimeWorldManager");
   }

   public <M extends BaseGameMap> World a(GameTemplate<M> gameTemplate, String text) {
      if (gameTemplate.c() == null) {
         return null;
      }

      try {
         SlimeWorld slimeWorld = this.c.loadWorld(this.slimeTemplateLoader, gameTemplate.a(), true, new SlimePropertyMap());
         this.c.generateWorld(slimeWorld.clone(text));
         return Bukkit.getWorld(text);
      } catch (Exception ex) {
         this.b.getLogger().sendWarn("Failed assigning template: " + gameTemplate.a());
         return null;
      }
   }

   public void a(GameTemplate<?> gameTemplate) {
      World world = gameTemplate.getMap().getLobby().getWorld();
      if (world != null) {
         CompletableFuture.runAsync(() -> {
            File file = new File(this.b.getEngine().getDataFolder(), "temp");
            file.mkdirs();

            try {
               File file2 = new File(Bukkit.getWorldContainer(), world.getName());
               File file3 = new File(file2, "region");
               if (file3.exists() && file3.isDirectory()) {
                  Files.a(file3, new File(file, "region"));
               } else {
                  Path path = Path.of("dimensions", "minecraft", "overworld", "region");
                  Files.a(new File(file2, path.toString()), new File(file, "region"));
               }

               this.c.importWorld(file, gameTemplate.a(), this.slimeTemplateLoader);
            } catch (Exception ex) {
               this.b.getSessions().f(gameTemplate.a());
               this.b.getLogger().sendWarn("Failed saving the template: " + ex.getMessage(), ex);
            } finally {
               Files.a(file);
            }
         });
      }
   }
}
