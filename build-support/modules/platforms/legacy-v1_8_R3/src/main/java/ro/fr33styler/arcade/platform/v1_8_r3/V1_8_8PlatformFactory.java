package ro.fr33styler.arcade.platform.v1_8_r3;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V1_8_8PlatformFactory implements VersionFactory<ServerPlatform> {
   public String a() {
      return "1.8.8";
   }

   public boolean a(String var1) {
      return var1.equals("1.8.8") || var1.equals("1.8.9");
   }

   public ServerPlatform a(Server var1) {
      return new V1_8_8Platform(var1);
   }
}
