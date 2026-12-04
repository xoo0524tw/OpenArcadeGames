package ro.fr33styler.arcade.platform.v26_2;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V26_2PlatformFactory implements VersionFactory<ServerPlatform> {
   public String a() {
      return "26.2+";
   }

   public boolean a(String var1) {
      int var2 = ServerVersion.a(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.b(var1) >= 2;
   }

   public ServerPlatform a(Server var1) {
      return new V26_2Platform(var1);
   }
}
