package ro.fr33styler.arcade.platform.v1_19_r3.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV1_19_4PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String getVersionLabel() {
      return "1.19.4";
   }

   public boolean supports(String var1) {
      return var1.equals("1.19.4");
   }

   public PropHuntPropFactory create(Server var1) {
      return new PropHuntV1_19_4PropFactory();
   }
}
