package ro.fr33styler.arcade.game.blockparty.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetArenaNameStep implements ChatSetupStep {
   private final BlockPartySetup blockPartySetup;

   public BlockPartySetArenaNameStep(BlockPartySetup blockPartySetup2) {
      this.blockPartySetup = blockPartySetup2;
   }

   public void sendInstructions() {
      this.blockPartySetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void onChatInput(String text) {
      this.blockPartySetup.getMap().setName(text);
      this.blockPartySetup.advanceStep(new BlockPartySetLobbySpawnStep(this.blockPartySetup));
   }
}
