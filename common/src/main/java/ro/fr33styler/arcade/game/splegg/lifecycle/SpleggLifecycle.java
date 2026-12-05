package ro.fr33styler.arcade.game.splegg.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.phase.SpleggPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class SpleggLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public SpleggLifecycle(SpleggGame spleggGame) {
      this.phase = new WaitingPhase(spleggGame);
      this.phase2 = new SpleggPlayingPhase(spleggGame);
      this.phase3 = new EndingPhase(spleggGame);
      this.phase4 = new ResettingPhase(spleggGame);
   }

   public Phase getWaiting() {
      return this.phase;
   }

   public Phase getPlaying() {
      return this.phase2;
   }

   public Phase getEnding() {
      return this.phase3;
   }

   public Phase getResetting() {
      return this.phase4;
   }
}
