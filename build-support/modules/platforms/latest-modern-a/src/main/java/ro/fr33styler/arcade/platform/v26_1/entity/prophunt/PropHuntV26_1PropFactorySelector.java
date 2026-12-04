package ro.fr33styler.arcade.platform.v26_1.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV26_1PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String a() {
      return "26.1";
   }

   public boolean a(String var1) {
      return var1.startsWith("26.1");
   }

   public PropHuntPropFactory a(Server var1) {
      return new PropHuntV26_1PropFactory();
   }
}
