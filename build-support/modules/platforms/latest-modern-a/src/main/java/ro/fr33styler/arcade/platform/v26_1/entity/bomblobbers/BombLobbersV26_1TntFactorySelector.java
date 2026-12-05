package ro.fr33styler.arcade.platform.v26_1.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV26_1TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "26.1";
   }

   public boolean supports(String var1) {
      return var1.startsWith("26.1");
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV26_1TntFactory();
   }
}
