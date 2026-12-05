package ro.fr33styler.arcade.platform.v1_20_r4.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV1_20_6PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String getVersionLabel() {
      return "1.20.6";
   }

   public boolean supports(String var1) {
      return var1.equals("1.20.5") || var1.equals("1.20.6");
   }

   public PropHuntPropFactory create(Server var1) {
      return new PropHuntV1_20_6PropFactory();
   }
}
