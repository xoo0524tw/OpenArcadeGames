package ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV1_20_6EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String a() {
      return "1.20.6";
   }

   public boolean a(String var1) {
      return var1.equals("1.20.5") || var1.equals("1.20.6");
   }

   public MiniWallsEntityFactory a(Server var1) {
      return new MiniWallsV1_20_6EntityFactory();
   }
}
