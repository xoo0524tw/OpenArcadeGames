package ro.fr33styler.arcade.platform.v1_21_r7.entity.bomblobbers;

import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class BombLobbersV1_21_11TntFactorySelector implements VersionFactory<BombLobbersTntFactory> {
   public String getVersionLabel() {
      return "1.21.11";
   }

   public boolean supports(String var1) {
      return var1.equals("1.21.11");
   }

   public BombLobbersTntFactory create(Server var1) {
      return new BombLobbersV1_21_11TntFactory();
   }
}
