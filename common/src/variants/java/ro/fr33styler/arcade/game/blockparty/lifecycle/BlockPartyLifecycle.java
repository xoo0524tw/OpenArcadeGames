package ro.fr33styler.arcade.game.blockparty.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.phase.BlockPartyEndingPhase;
import ro.fr33styler.arcade.game.blockparty.phase.BlockPartyPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class BlockPartyLifecycle implements Lifecycle {
   private final Phase a;
   private final Phase b;
   private final Phase c;
   private final Phase d;

   public BlockPartyLifecycle(BlockPartyGame var1) {
      this.a = new WaitingPhase(var1);
      this.b = new BlockPartyPlayingPhase(var1);
      this.c = new BlockPartyEndingPhase(var1);
      this.d = new ResettingPhase(var1);
   }

   public Phase getWaiting() {
      return this.a;
   }

   public Phase getPlaying() {
      return this.b;
   }

   public Phase getEnding() {
      return this.c;
   }

   public Phase getResetting() {
      return this.d;
   }
}
