package ro.fr33styler.arcade.integration.world.advancedslimepaper;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class AdvancedSlimePaperIntegration extends PluginIntegration {
   private final AbstractGameManager a;

   public AdvancedSlimePaperIntegration(AbstractGameManager var1) {
      this.a = var1;
   }

   @Override
   public boolean a() {
      return Bukkit.getPluginManager().getPlugin("ASPaperPlugin") != null;
   }

   @Override
   public void b() {
      this.a.a(new AdvancedSlimeWorldProvider(this.a));
   }

   @Override
   public void c() {
      this.a.a((ro.fr33styler.arcade.engine.world.spi.WorldProvider)null);
   }
}
