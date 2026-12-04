package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.integration.PluginIntegration;

import org.bukkit.Bukkit;

public class PlaceholderApiIntegration extends PluginIntegration {
   private final DefaultEngine a;

   public PlaceholderApiIntegration(DefaultEngine var1) {
      this.a = var1;
   }

   @Override
   public boolean a() {
      return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
   }

   @Override
   public void b() {
      this.a.a(new PlaceholderApiResolver());
   }

   @Override
   public void c() {
      this.a.a((ro.fr33styler.arcade.integration.placeholderapi.PlaceholderApiResolver)null);
   }
}
