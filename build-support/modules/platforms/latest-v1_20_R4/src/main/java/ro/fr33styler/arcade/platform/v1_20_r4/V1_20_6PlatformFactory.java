package ro.fr33styler.arcade.platform.v1_20_r4;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V1_20_6PlatformFactory implements VersionFactory<ServerPlatform> {
   public String a() {
      return "1.20.6";
   }

   public boolean a(String var1) {
      return var1.equals("1.20.5") || var1.equals("1.20.6");
   }

   public ServerPlatform a(Server var1) {
      return new V1_20_6Platform(var1);
   }
}
