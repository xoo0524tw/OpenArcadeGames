package ro.fr33styler.arcade.integration;

import java.util.ArrayList;
import java.util.List;

public class IntegrationManager {
   private final List<PluginIntegration> integrations = new ArrayList<>();

   public void register(PluginIntegration pluginIntegration) {
      this.integrations.add(pluginIntegration);
      if (pluginIntegration.canEnable()) {
         pluginIntegration.onEnable();
         pluginIntegration.setEnabled(true);
      }
   }

   public void disableAll() {
      for (PluginIntegration pluginIntegration : this.integrations) {
         if (pluginIntegration.isEnabled()) {
            pluginIntegration.onDisable();
            pluginIntegration.setEnabled(false);
         }
      }
   }
}
