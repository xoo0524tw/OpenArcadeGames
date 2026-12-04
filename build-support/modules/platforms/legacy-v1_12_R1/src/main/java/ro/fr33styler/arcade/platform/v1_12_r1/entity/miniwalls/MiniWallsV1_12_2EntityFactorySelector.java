package ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV1_12_2EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String a() {
      return "1.12.2";
   }

   public boolean a(String var1) {
      return var1.equals("1.12.2");
   }

   public MiniWallsEntityFactory a(Server var1) {
      return new MiniWallsV1_12_2EntityFactory();
   }
}
