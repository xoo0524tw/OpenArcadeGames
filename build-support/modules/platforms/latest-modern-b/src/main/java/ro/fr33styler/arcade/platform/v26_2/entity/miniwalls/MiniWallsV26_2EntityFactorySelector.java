package ro.fr33styler.arcade.platform.v26_2.entity.miniwalls;

import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class MiniWallsV26_2EntityFactorySelector implements VersionFactory<MiniWallsEntityFactory> {
   public String a() {
      return "26.2+";
   }

   public boolean a(String var1) {
      int var2 = ServerVersion.a(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.b(var1) >= 2;
   }

   public MiniWallsEntityFactory a(Server var1) {
      return new MiniWallsV26_2EntityFactory();
   }
}
