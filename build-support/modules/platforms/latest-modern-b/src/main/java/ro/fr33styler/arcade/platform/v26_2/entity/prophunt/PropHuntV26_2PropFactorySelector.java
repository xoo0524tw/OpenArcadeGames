package ro.fr33styler.arcade.platform.v26_2.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV26_2PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String a() {
      return "26.2+";
   }

   public boolean a(String var1) {
      int var2 = ServerVersion.a(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.b(var1) >= 2;
   }

   public PropHuntPropFactory a(Server var1) {
      return new PropHuntV26_2PropFactory();
   }
}
