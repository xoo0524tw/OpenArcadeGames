package ro.fr33styler.arcade.platform.v26_1;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V26_1PlatformFactory implements VersionFactory<ServerPlatform> {
   public String getVersionLabel() {
      return "26.1";
   }

   public boolean supports(String var1) {
      return var1.startsWith("26.1");
   }

   public ServerPlatform create(Server var1) {
      return new V26_1Platform(var1);
   }
}
