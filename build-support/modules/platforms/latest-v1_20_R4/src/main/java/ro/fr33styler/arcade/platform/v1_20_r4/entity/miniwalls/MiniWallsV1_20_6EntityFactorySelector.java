package ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV1_20_6EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String getVersionLabel() {
      return "1.20.6";
   }

   public boolean supports(String var1) {
      return var1.equals("1.20.5") || var1.equals("1.20.6");
   }

   public MiniWallsEntityFactory create(Server var1) {
      return new MiniWallsV1_20_6EntityFactory();
   }
}
