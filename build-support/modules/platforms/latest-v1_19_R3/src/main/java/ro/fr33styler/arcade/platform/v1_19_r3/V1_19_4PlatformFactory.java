package ro.fr33styler.arcade.platform.v1_19_r3;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V1_19_4PlatformFactory implements VersionFactory<ServerPlatform> {
   public String getVersionLabel() {
      return "1.19.4";
   }

   public boolean supports(String var1) {
      return var1.equals("1.19.4");
   }

   public ServerPlatform create(Server var1) {
      return new V1_19_4Platform(var1);
   }
}
