package ro.fr33styler.arcade.integration;

public abstract class PluginIntegration {
   private boolean enabled;

   public abstract boolean canEnable();

   public boolean isEnabled() {
      return this.enabled;
   }

   void setEnabled(boolean flag) {
      this.enabled = flag;
   }

   public abstract void onEnable();

   public abstract void onDisable();
}
