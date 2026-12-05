package ro.fr33styler.arcade.platform.v26_2.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV26_2PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String getVersionLabel() {
      return "26.2+";
   }

   public boolean supports(String var1) {
      int var2 = ServerVersion.parseMajorVersion(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.parseMinorVersion(var1) >= 2;
   }

   public PropHuntPropFactory create(Server var1) {
      return new PropHuntV26_2PropFactory();
   }
}
