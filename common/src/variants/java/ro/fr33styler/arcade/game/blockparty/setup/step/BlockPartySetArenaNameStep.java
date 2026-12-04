package ro.fr33styler.arcade.game.blockparty.setup.step;

import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetArenaNameStep implements ChatSetupStep {
   private final BlockPartySetup a;

   public BlockPartySetArenaNameStep(BlockPartySetup var1) {
      this.a = var1;
   }

   public void c() {
      this.a.a().sendMessage("§e  Type the arena name in chat.");
   }

   public void a(String var1) {
      this.a.i().b(var1);
      this.a.a(new BlockPartySetLobbySpawnStep(this.a));
   }
}
