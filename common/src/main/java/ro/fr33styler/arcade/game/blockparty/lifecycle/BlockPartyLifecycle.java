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
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public BlockPartyLifecycle(BlockPartyGame blockPartyGame) {
      this.phase = new WaitingPhase(blockPartyGame);
      this.playingPhase = new BlockPartyPlayingPhase(blockPartyGame);
      this.endingPhase = new BlockPartyEndingPhase(blockPartyGame);
      this.resettingPhase = new ResettingPhase(blockPartyGame);
   }

   public Phase getWaiting() {
      return this.phase;
   }

   public Phase getPlaying() {
      return this.playingPhase;
   }

   public Phase getEnding() {
      return this.endingPhase;
   }

   public Phase getResetting() {
      return this.resettingPhase;
   }
}
