package ro.fr33styler.arcade.platform.v1_20_r4.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV1_20_6TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "1.20.6";
   }

   public boolean supports(String var1) {
      return var1.equals("1.20.5") || var1.equals("1.20.6");
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV1_20_6TntFactory();
   }
}
