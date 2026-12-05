package ro.fr33styler.arcade.platform.v1_21_r7;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V1_21_11PlatformFactory implements VersionFactory<ServerPlatform> {
   public String getVersionLabel() {
      return "1.21.11";
   }

   public boolean supports(String var1) {
      return var1.equals("1.21.11");
   }

   public ServerPlatform create(Server var1) {
      return new V1_21_11Platform(var1);
   }
}
