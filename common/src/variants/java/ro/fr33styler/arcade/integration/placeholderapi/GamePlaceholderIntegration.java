package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class GamePlaceholderIntegration extends PluginIntegration {
   private GamePlaceholderExpansion a;
   private final AbstractGameManager b;

   public GamePlaceholderIntegration(AbstractGameManager var1) {
      this.b = var1;
   }

   @Override
   public boolean a() {
      return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
   }

   @Override
   public void b() {
      this.a = new GamePlaceholderExpansion(this.b);
      this.a.register();
   }

   @Override
   public void c() {
      this.a.unregister();
   }
}
