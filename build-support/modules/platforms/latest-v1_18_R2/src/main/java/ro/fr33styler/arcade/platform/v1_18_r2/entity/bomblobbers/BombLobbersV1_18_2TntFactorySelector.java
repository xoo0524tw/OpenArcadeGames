package ro.fr33styler.arcade.platform.v1_18_r2.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV1_18_2TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "1.18.2";
   }

   public boolean supports(String var1) {
      return var1.equals("1.18.2");
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV1_18_2TntFactory();
   }
}
