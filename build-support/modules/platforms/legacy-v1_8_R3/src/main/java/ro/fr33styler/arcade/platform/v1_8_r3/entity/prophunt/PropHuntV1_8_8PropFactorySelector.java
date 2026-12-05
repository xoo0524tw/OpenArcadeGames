package ro.fr33styler.arcade.platform.v1_8_r3.entity.prophunt;

import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PropHuntV1_8_8PropFactorySelector implements VersionFactory<PropHuntPropFactory> {
   public String getVersionLabel() {
      return "1.8.8";
   }

   public boolean supports(String var1) {
      return var1.equals("1.8.8") || var1.equals("1.8.9");
   }

   public PropHuntPropFactory create(Server var1) {
      return new PropHuntV1_8_8PropFactory();
   }
}
