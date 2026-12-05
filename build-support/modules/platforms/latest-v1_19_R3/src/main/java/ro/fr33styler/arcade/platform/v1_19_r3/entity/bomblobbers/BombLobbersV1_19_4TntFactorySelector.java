package ro.fr33styler.arcade.platform.v1_19_r3.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV1_19_4TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "1.19.4";
   }

   public boolean supports(String var1) {
      return var1.equals("1.19.4");
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV1_19_4TntFactory();
   }
}
