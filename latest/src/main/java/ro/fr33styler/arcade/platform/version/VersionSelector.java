package ro.fr33styler.arcade.platform.version;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.v1_18_r2.V1_18_2PlatformFactory;
import ro.fr33styler.arcade.platform.v1_19_r3.V1_19_4PlatformFactory;
import ro.fr33styler.arcade.platform.v1_20_r4.V1_20_6PlatformFactory;
import ro.fr33styler.arcade.platform.v1_21_r7.V1_21_11PlatformFactory;
import ro.fr33styler.arcade.platform.v26_1.V26_1PlatformFactory;
import ro.fr33styler.arcade.platform.v26_2.V26_2PlatformFactory;

import org.bukkit.Bukkit;

public class VersionSelector<T> {
   private final VersionFactory<T>[] a;

   @SafeVarargs
   public VersionSelector(VersionFactory<T>... var1) {
      this.a = var1;
   }

   public T a() {
      for (VersionFactory var4 : this.a) {
         if (var4.a(ServerVersion.a)) {
            return (T)var4.a(Bukkit.getServer());
         }
      }

      return null;
   }

   public String[] b() {
      String[] var1 = new String[this.a.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = this.a[var2].a();
      }

      return var1;
   }

   public static VersionSelector<ServerPlatform> c() {
      return new VersionSelector<>(
         new V1_18_2PlatformFactory(),
         new V1_19_4PlatformFactory(),
         new V1_20_6PlatformFactory(),
         new V1_21_11PlatformFactory(),
         new V26_1PlatformFactory(),
         new V26_2PlatformFactory()
      );
   }
}
