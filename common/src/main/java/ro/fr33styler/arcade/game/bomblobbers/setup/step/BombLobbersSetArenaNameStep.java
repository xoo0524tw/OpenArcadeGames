package ro.fr33styler.arcade.game.bomblobbers.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersSetArenaNameStep implements ChatSetupStep {
   private final BombLobbersSetup bombLobbersSetup;

   public BombLobbersSetArenaNameStep(BombLobbersSetup bombLobbersSetup2) {
      this.bombLobbersSetup = bombLobbersSetup2;
   }

   public void sendInstructions() {
      this.bombLobbersSetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.bombLobbersSetup.getMap().setName(text);
      this.bombLobbersSetup.advanceStep(new BombLobbersSetLobbySpawnStep(this.bombLobbersSetup));
   }
}
