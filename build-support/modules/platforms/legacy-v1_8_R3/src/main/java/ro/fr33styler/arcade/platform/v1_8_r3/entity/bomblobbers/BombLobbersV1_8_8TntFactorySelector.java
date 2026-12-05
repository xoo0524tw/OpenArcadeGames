package ro.fr33styler.arcade.platform.v1_8_r3.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV1_8_8TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "1.8.8";
   }

   public boolean supports(String var1) {
      return var1.equals("1.8.8") || var1.equals("1.8.9");
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV1_8_8TntFactory();
   }
}
