package ro.fr33styler.arcade.game.templerun.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunSetArenaNameStep implements ChatSetupStep {
   private final TempleRunSetup templeRunSetup;

   public TempleRunSetArenaNameStep(TempleRunSetup templeRunSetup2) {
      this.templeRunSetup = templeRunSetup2;
   }

   public void sendInstructions() {
      this.templeRunSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.templeRunSetup.getMap().setName(text);
      this.templeRunSetup.advanceStep(new TempleRunSetLobbySpawnStep(this.templeRunSetup));
   }
}
