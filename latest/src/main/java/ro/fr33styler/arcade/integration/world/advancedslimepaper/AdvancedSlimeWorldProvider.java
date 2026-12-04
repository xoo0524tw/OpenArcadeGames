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
   private final AdvancedSlimeTemplateLoader a;
   private final AbstractGameManager b;
   private final AdvancedSlimePaperAPI c = AdvancedSlimePaperAPI.instance();

   public AdvancedSlimeWorldProvider(AbstractGameManager var1) {
      this.b = var1;
      this.a = new AdvancedSlimeTemplateLoader(var1);
   }

   public <M extends BaseGameMap> World a(GameTemplate<M> var1, String var2) {
      if (var1.c() == null) {
         return null;
      }

      try {
         SlimeWorld var3 = re$readWorld(this.c, this.a, var1.a(), true, new SlimePropertyMap());
         return this.c.loadWorld(var3.clone(var2), true).getBukkitWorld();
      } catch (IOException | SlimeException var4) {
         this.b.b().sendWarn("Failed assigning template: " + var1.a());
         return null;
      }
   }

   private static SlimeWorld re$readWorld(
      AdvancedSlimePaperAPI var1,
      com.infernalsuite.asp.api.loaders.SlimeLoader var2,
      String var3,
      boolean var4,
      SlimePropertyMap var5
   ) throws IOException {
      return var1.readWorld(var2, var3, var4, var5);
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

               this.c.saveWorld(this.c.readVanillaWorld(var3, var1.a(), this.a));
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
