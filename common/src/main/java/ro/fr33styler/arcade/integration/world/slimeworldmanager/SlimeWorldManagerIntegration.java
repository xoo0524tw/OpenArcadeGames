package ro.fr33styler.arcade.integration.world.slimeworldmanager;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.world.spi.WorldProvider;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class SlimeWorldManagerIntegration extends PluginIntegration {
   private final AbstractGameManager a;

   public SlimeWorldManagerIntegration(AbstractGameManager abstractGameManager) {
      this.a = abstractGameManager;
   }

   @Override
   public boolean a() {
      return Bukkit.getPluginManager().getPlugin("SlimeWorldManager") != null;
   }

   @Override
   public void b() {
      this.a.setWorldProvider(new SlimeWorldProvider(this.a));
   }

   @Override
   public void c() {
      this.a.setWorldProvider((ro.fr33styler.arcade.engine.world.spi.WorldProvider)null);
   }
}
