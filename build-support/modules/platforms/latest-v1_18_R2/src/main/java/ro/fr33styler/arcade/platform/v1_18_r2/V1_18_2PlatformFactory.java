package ro.fr33styler.arcade.platform.v1_18_r2;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V1_18_2PlatformFactory implements VersionFactory<ServerPlatform> {
   public String getVersionLabel() {
      return "1.18.2";
   }

   public boolean supports(String var1) {
      return var1.equals("1.18.2");
   }

   public ServerPlatform create(Server var1) {
      return new V1_18_2Platform(var1);
   }
}
