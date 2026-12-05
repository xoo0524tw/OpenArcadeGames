package ro.fr33styler.arcade.platform.v26_2.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV26_2TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "26.2+";
   }

   public boolean supports(String var1) {
      int var2 = ServerVersion.parseMajorVersion(var1);
      return var2 >= 27 || var2 == 26 && ServerVersion.parseMinorVersion(var1) >= 2;
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV26_2TntFactory();
   }
}
