package ro.fr33styler.arcade.game.blockparty.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetArenaNameStep implements ChatSetupStep {
   private final BlockPartySetup blockPartySetup;

   public BlockPartySetArenaNameStep(BlockPartySetup blockPartySetup2) {
      this.blockPartySetup = blockPartySetup2;
   }

   public void c() {
      this.blockPartySetup.getUser().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String text) {
      this.blockPartySetup.getMap().setName(text);
      this.blockPartySetup.a(new BlockPartySetLobbySpawnStep(this.blockPartySetup));
   }
}
