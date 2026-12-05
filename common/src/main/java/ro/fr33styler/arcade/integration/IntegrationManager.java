package ro.fr33styler.arcade.integration;

import java.util.ArrayList;
import java.util.List;

public class IntegrationManager {
   private final List<PluginIntegration> list = new ArrayList<>();

   public void a(PluginIntegration pluginIntegration) {
      this.list.add(pluginIntegration);
      if (pluginIntegration.a()) {
         pluginIntegration.b();
         pluginIntegration.a(true);
      }
   }

   public void a() {
      for (PluginIntegration pluginIntegration : this.list) {
         if (pluginIntegration.d()) {
            pluginIntegration.c();
            pluginIntegration.a(false);
         }
      }
   }
}
