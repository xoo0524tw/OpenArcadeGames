package ro.fr33styler.arcade.platform.v26_2;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class V26_2PlatformFactory implements VersionFactory<ServerPlatform> {
   public String getVersionLabel() {
      return "26.2+";
   }

   public boolean supports(String var1) {
      int var2 = ServerVersion.parseMajorVersion(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.parseMinorVersion(var1) >= 2;
   }

   public ServerPlatform create(Server var1) {
      return new V26_2Platform(var1);
   }
}
