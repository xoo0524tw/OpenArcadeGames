package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class GamePlaceholderIntegration extends PluginIntegration {
   private GamePlaceholderExpansion gamePlaceholderExpansion;
   private final AbstractGameManager b;

   public GamePlaceholderIntegration(AbstractGameManager abstractGameManager) {
      this.b = abstractGameManager;
   }

   @Override
   public boolean a() {
      return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
   }

   @Override
   public void b() {
      this.gamePlaceholderExpansion = new GamePlaceholderExpansion(this.b);
      this.gamePlaceholderExpansion.register();
   }

   @Override
   public void c() {
      this.gamePlaceholderExpansion.unregister();
   }
}
