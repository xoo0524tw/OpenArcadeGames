package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class PlaceholderApiIntegration extends PluginIntegration {
   private final DefaultEngine engine;

   public PlaceholderApiIntegration(DefaultEngine engine2) {
      this.engine = engine2;
   }

   @Override
   public boolean canEnable() {
      return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
   }

   @Override
   public void onEnable() {
      this.engine.setPlaceholderResolver(new PlaceholderApiResolver());
   }

   @Override
   public void onDisable() {
      this.engine.setPlaceholderResolver((ro.fr33styler.arcade.integration.placeholderapi.PlaceholderApiResolver)null);
   }
}
