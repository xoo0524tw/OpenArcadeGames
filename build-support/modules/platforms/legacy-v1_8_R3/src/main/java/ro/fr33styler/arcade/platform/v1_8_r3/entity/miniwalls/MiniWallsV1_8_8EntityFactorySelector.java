package ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV1_8_8EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String a() {
      return "1.8.8";
   }

   public boolean a(String var1) {
      return var1.equals("1.8.8") || var1.equals("1.8.9");
   }

   public MiniWallsEntityFactory a(Server var1) {
      return new MiniWallsV1_8_8EntityFactory();
   }
}
