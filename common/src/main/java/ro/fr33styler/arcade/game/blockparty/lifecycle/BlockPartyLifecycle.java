package ro.fr33styler.arcade.game.blockparty.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.phase.BlockPartyEndingPhase;
import ro.fr33styler.arcade.game.blockparty.phase.BlockPartyPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class BlockPartyLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase phase5;
   private final Phase phase2;
   private final Phase phase3;

   public BlockPartyLifecycle(BlockPartyGame blockPartyGame) {
      this.phase = new WaitingPhase(blockPartyGame);
      this.phase5 = new BlockPartyPlayingPhase(blockPartyGame);
      this.phase2 = new BlockPartyEndingPhase(blockPartyGame);
      this.phase3 = new ResettingPhase(blockPartyGame);
   }

   public Phase getWaiting() {
      return this.phase;
   }

   public Phase getPlaying() {
      return this.phase5;
   }

   public Phase getEnding() {
      return this.phase2;
   }

   public Phase getResetting() {
      return this.phase3;
   }
}
