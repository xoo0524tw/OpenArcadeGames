package ro.fr33styler.arcade.game.tntrun.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetArenaNameStep implements ChatSetupStep {
   private final TNTRunSetup tNTRunSetup;

   public TNTRunSetArenaNameStep(TNTRunSetup tNTRunSetup2) {
      this.tNTRunSetup = tNTRunSetup2;
   }

   public void sendInstructions() {
      this.tNTRunSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.tNTRunSetup.getMap().setName(text);
      this.tNTRunSetup.advanceStep(new TNTRunSetLobbySpawnStep(this.tNTRunSetup));
   }
}
