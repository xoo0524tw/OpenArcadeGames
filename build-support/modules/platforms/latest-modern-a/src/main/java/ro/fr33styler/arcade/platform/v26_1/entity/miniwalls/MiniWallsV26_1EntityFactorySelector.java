package ro.fr33styler.arcade.platform.v26_1.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV26_1EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String getVersionLabel() {
      return "26.1";
   }

   public boolean supports(String var1) {
      return var1.startsWith("26.1");
   }

   public MiniWallsEntityFactory create(Server var1) {
      return new MiniWallsV26_1EntityFactory();
   }
}
