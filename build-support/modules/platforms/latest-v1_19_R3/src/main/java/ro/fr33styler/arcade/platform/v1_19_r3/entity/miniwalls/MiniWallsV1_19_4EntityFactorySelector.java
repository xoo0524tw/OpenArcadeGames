package ro.fr33styler.arcade.platform.v1_19_r3.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV1_19_4EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String getVersionLabel() {
      return "1.19.4";
   }

   public boolean supports(String var1) {
      return var1.equals("1.19.4");
   }

   public MiniWallsEntityFactory create(Server var1) {
      return new MiniWallsV1_19_4EntityFactory();
   }
}
