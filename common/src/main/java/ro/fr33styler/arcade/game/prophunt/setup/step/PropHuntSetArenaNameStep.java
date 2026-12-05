package ro.fr33styler.arcade.game.prophunt.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntSetArenaNameStep implements ChatSetupStep {
   private final PropHuntSetup propHuntSetup;

   public PropHuntSetArenaNameStep(PropHuntSetup propHuntSetup2) {
      this.propHuntSetup = propHuntSetup2;
   }

   public void c() {
      this.propHuntSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.propHuntSetup.getMap35().setName(text);
      this.propHuntSetup.a(new PropHuntSetLobbySpawnStep(this.propHuntSetup));
   }
}
