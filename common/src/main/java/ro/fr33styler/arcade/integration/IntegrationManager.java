package ro.fr33styler.arcade.integration;

import java.util.ArrayList;
import java.util.List;

public class IntegrationManager {
   private final List<PluginIntegration> a = new ArrayList<>();

   public void a(PluginIntegration var1) {
      this.a.add(var1);
      if (var1.a()) {
         var1.b();
         var1.a(true);
      }
   }

   public void a() {
      for (PluginIntegration var2 : this.a) {
         if (var2.d()) {
            var2.c();
            var2.a(false);
         }
      }
   }
}
