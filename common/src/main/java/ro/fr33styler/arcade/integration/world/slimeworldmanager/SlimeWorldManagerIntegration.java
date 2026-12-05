package ro.fr33styler.arcade.integration.world.slimeworldmanager;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class SlimeWorldManagerIntegration extends PluginIntegration {
   private final AbstractGameManager manager;

   public SlimeWorldManagerIntegration(AbstractGameManager abstractGameManager) {
      this.manager = abstractGameManager;
   }

   @Override
   public boolean canEnable() {
      return Bukkit.getPluginManager().getPlugin("SlimeWorldManager") != null;
   }

   @Override
   public void onEnable() {
      this.manager.setWorldProvider(new SlimeWorldProvider(this.manager));
   }

   @Override
   public void onDisable() {
      this.manager.setWorldProvider((ro.fr33styler.arcade.engine.world.spi.WorldProvider)null);
   }
}
