package ro.fr33styler.arcade.game.splegg.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggSetArenaNameStep implements ChatSetupStep {
   private final SpleggSetup spleggSetup;

   public SpleggSetArenaNameStep(SpleggSetup spleggSetup2) {
      this.spleggSetup = spleggSetup2;
   }

   public void sendInstructions() {
      this.spleggSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.spleggSetup.getMap().setName(text);
      this.spleggSetup.advanceStep(new SpleggSetLobbySpawnStep(this.spleggSetup));
   }
}
