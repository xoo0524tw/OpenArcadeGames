package ro.fr33styler.arcade.game.partygames.platform;

import ro.fr33styler.arcade.platform.v1_12_r1.entity.partygames.PartyGamesV1_12_2FallingBlockFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PartyGamesV1_12_2FallingBlockFactorySelector implements VersionFactory<PartyGamesFallingBlockFactory> {
   public String getVersionLabel() {
      return "1.12.2";
   }

   public boolean supports(String text) {
      return text.equals("1.12.2");
   }

   public PartyGamesFallingBlockFactory create(Server server) {
      return new PartyGamesV1_12_2FallingBlockFactory();
   }
}
