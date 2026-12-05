package ro.fr33styler.arcade.integration.world.advancedslimepaper;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class AdvancedSlimePaperIntegration extends PluginIntegration {
   private final AbstractGameManager manager;

   public AdvancedSlimePaperIntegration(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   @Override
   public boolean canEnable() {
      return Bukkit.getPluginManager().getPlugin("ASPaperPlugin") != null;
   }

   @Override
   public void onEnable() {
      this.manager.setWorldProvider(new AdvancedSlimeWorldProvider(this.manager));
   }

   @Override
   public void onDisable() {
      this.manager.setWorldProvider((ro.fr33styler.arcade.engine.world.spi.WorldProvider)null);
   }
}
