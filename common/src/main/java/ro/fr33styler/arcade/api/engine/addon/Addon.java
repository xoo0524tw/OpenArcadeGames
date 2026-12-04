package ro.fr33styler.arcade.api.engine.addon;

import java.io.File;
import org.apache.commons.lang.Validate;
import org.bukkit.Server;
import ro.fr33styler.arcade.api.engine.Engine;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;

public abstract class Addon {
   private File file;
   private Engine engine;
   private File dataFolder;
   private BasicLogger logger;
   private AddonDescription description;

   public final void initialize(Engine var1, AddonDescription var2, File var3, File var4) {
      Validate.isTrue(this.engine == null, "You cannot modify this once it's been set!");
      this.file = var4;
      this.engine = var1;
      this.dataFolder = var3;
      this.description = var2;
      this.logger = new BasicLogger(var2.getId());
   }

   public Engine getEngine() {
      return this.engine;
   }

   public BasicLogger getLogger() {
      return this.logger;
   }

   public File getFile() {
      return this.file;
   }

   public File getDataFolder() {
      return this.dataFolder;
   }

   public Server getServer() {
      return this.engine.getPlugin().getServer();
   }

   public AddonManager getAddonManager() {
      return this.engine.getAddonManager();
   }

   public AddonDescription getDescription() {
      return this.description;
   }

   public abstract void onLoad();

   public abstract void onUnload();
}
