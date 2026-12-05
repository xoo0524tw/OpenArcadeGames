package ro.fr33styler.arcade.game.partygames.platform;

import ro.fr33styler.arcade.platform.v1_8_r3.entity.partygames.PartyGamesV1_8_8FallingBlockFactory;
import ro.fr33styler.arcade.platform.version.VersionFactory;

import org.bukkit.Server;

public class PartyGamesV1_8_8FallingBlockFactorySelector implements VersionFactory<PartyGamesFallingBlockFactory> {
   public String getVersionLabel() {
      return "1.8.8";
   }

   public boolean supports(String text) {
      return text.equals("1.8.8") || text.equals("1.8.9");
   }

   public PartyGamesFallingBlockFactory create(Server server) {
      return new PartyGamesV1_8_8FallingBlockFactory();
   }
}
