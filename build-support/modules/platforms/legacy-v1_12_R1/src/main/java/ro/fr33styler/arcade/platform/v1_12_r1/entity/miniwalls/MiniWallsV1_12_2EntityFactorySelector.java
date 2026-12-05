package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV1_12_2EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String getVersionLabel() {
      return "1.12.2";
   }

   public boolean supports(String var1) {
      return var1.equals("1.12.2");
   }

   public MiniWallsEntityFactory create(Server var1) {
      return new MiniWallsV1_12_2EntityFactory();
   }
}
