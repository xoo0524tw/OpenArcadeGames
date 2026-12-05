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
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public SpleggLifecycle(SpleggGame spleggGame) {
      this.phase = new WaitingPhase(spleggGame);
      this.playingPhase = new SpleggPlayingPhase(spleggGame);
      this.endingPhase = new EndingPhase(spleggGame);
      this.resettingPhase = new ResettingPhase(spleggGame);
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
