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
   private final SlimeTemplateLoader a;
   private final AbstractGameManager b;
   private final SlimePlugin c;

   public SlimeWorldProvider(AbstractGameManager var1) {
      this.b = var1;
      this.a = new SlimeTemplateLoader(var1);
      this.c = (SlimePlugin)Bukkit.getPluginManager().getPlugin("SlimeWorldManager");
   }

   public <M extends BaseGameMap> World a(GameTemplate<M> var1, String var2) {
      if (var1.c() == null) {
         return null;
      }

      try {
         SlimeWorld var3 = this.c.loadWorld(this.a, var1.a(), true, new SlimePropertyMap());
         this.c.generateWorld(var3.clone(var2));
         return Bukkit.getWorld(var2);
      } catch (Exception var4) {
         this.b.b().sendWarn("Failed assigning template: " + var1.a());
         return null;
      }
   }

   public void a(GameTemplate<?> var1) {
      World var2 = var1.b().b().getWorld();
      if (var2 != null) {
         CompletableFuture.runAsync(() -> {
            File var3 = new File(this.b.d().getDataFolder(), "temp");
            var3.mkdirs();

            try {
               File var4 = new File(Bukkit.getWorldContainer(), var2.getName());
               File var5 = new File(var4, "region");
               if (var5.exists() && var5.isDirectory()) {
                  Files.a(var5, new File(var3, "region"));
               } else {
                  Path var6 = Path.of("dimensions", "minecraft", "overworld", "region");
                  Files.a(new File(var4, var6.toString()), new File(var3, "region"));
               }

               this.c.importWorld(var3, var1.a(), this.a);
            } catch (Exception var10) {
               this.b.getSessions().f(var1.a());
               this.b.b().sendWarn("Failed saving the template: " + var10.getMessage(), var10);
            } finally {
               Files.a(var3);
            }
         });
      }
   }
}
