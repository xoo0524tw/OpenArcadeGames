package ro.fr33styler.arcade.game.quake.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.quake.setup.QuakeSetup;

public class QuakeSetArenaNameStep implements ChatSetupStep {
   private final QuakeSetup quakeSetup;

   public QuakeSetArenaNameStep(QuakeSetup quakeSetup2) {
      this.quakeSetup = quakeSetup2;
   }

   public void sendInstructions() {
      this.quakeSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.quakeSetup.getMap().setName(text);
      this.quakeSetup.advanceStep(new QuakeSetLobbySpawnStep(this.quakeSetup));
   }
}
