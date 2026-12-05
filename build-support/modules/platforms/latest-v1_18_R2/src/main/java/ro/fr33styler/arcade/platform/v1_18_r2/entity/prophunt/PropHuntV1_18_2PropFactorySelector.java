package ro.fr33styler.arcade.platform.v1_18_r2.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV1_18_2PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String getVersionLabel() {
      return "1.18.2";
   }

   public boolean supports(String var1) {
      return var1.equals("1.18.2");
   }

   public PropHuntPropFactory create(Server var1) {
      return new PropHuntV1_18_2PropFactory();
   }
}
