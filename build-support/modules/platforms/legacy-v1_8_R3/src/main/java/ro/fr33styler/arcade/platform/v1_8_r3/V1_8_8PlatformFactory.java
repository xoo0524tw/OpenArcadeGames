package ro.fr33styler.arcade.platform.v1_8_r3;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V1_8_8PlatformFactory implements VersionFactory<ServerPlatform> {
   public String getVersionLabel() {
      return "1.8.8";
   }

   public boolean supports(String var1) {
      return var1.equals("1.8.8") || var1.equals("1.8.9");
   }

   public ServerPlatform create(Server var1) {
      return new V1_8_8Platform(var1);
   }
}
