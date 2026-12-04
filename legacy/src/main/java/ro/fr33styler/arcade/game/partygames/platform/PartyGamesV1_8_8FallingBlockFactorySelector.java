package ro.fr33styler.arcade.game.partygames.platform;

import ro.fr33styler.arcade.platform.v1_8_r3.entity.partygames.PartyGamesV1_8_8FallingBlockFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PartyGamesV1_8_8FallingBlockFactorySelector implements VersionFactory<PartyGamesFallingBlockFactory> {
   public String a() {
      return "1.8.8";
   }

   public boolean a(String var1) {
      return var1.equals("1.8.8") || var1.equals("1.8.9");
   }

   public PartyGamesFallingBlockFactory a(Server var1) {
      return new PartyGamesV1_8_8FallingBlockFactory();
   }
}
