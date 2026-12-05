package ro.fr33styler.arcade.platform.version;

import org.bukkit.Bukkit;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class VersionSelector<T> {
   private final VersionFactory<T>[] factories;

   @SafeVarargs
   public VersionSelector(VersionFactory<T>... factories) {
      this.factories = factories;
   }

   public T select() {
      for (VersionFactory<T> versionFactory : this.factories) {
         if (versionFactory.supports(ServerVersion.VERSION_STRING)) {
            return versionFactory.create(Bukkit.getServer());
         }
      }

      return null;
   }

   public String[] getSupportedVersions() {
      String[] labels = new String[this.factories.length];

      for (int index = 0; index < labels.length; index++) {
         labels[index] = this.factories[index].getVersionLabel();
      }

      return labels;
   }

   public static VersionSelector<ServerPlatform> createPlatformSelector() {
      return VersionAdapters.get().createPlatformSelector();
   }
}
