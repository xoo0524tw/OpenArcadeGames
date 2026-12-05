package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class GamePlaceholderIntegration extends PluginIntegration {
   private GamePlaceholderExpansion gamePlaceholderExpansion;
   private final AbstractGameManager manager;

   public GamePlaceholderIntegration(AbstractGameManager abstractGameManager) {
      this.manager = abstractGameManager;
   }

   @Override
   public boolean canEnable() {
      return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
   }

   @Override
   public void onEnable() {
      this.gamePlaceholderExpansion = new GamePlaceholderExpansion(this.manager);
      this.gamePlaceholderExpansion.register();
   }

   @Override
   public void onDisable() {
      this.gamePlaceholderExpansion.unregister();
   }
}
