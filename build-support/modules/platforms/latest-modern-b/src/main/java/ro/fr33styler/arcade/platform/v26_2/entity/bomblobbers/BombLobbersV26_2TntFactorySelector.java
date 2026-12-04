package ro.fr33styler.arcade.platform.v26_2.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV26_2TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String a() {
      return "26.2+";
   }

   public boolean a(String var1) {
      int var2 = ServerVersion.a(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.b(var1) >= 2;
   }

   public BombLobbersTntFactory a(Server var1) {
      return new BombLobbersV26_2TntFactory();
   }
}
