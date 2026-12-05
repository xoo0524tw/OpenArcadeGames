package ro.fr33styler.arcade.platform.v26_2.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV26_2EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String getVersionLabel() {
      return "26.2+";
   }

   public boolean supports(String var1) {
      int var2 = ServerVersion.parseMajorVersion(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.parseMinorVersion(var1) >= 2;
   }

   public MiniWallsEntityFactory create(Server var1) {
      return new MiniWallsV26_2EntityFactory();
   }
}
