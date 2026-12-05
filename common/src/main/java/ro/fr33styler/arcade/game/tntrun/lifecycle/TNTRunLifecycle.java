package ro.fr33styler.arcade.game.tntrun.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.phase.TNTRunPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class TNTRunLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public TNTRunLifecycle(TNTRunGame tNTRunGame) {
      this.phase = new WaitingPhase(tNTRunGame);
      this.playingPhase = new TNTRunPlayingPhase(tNTRunGame);
      this.endingPhase = new EndingPhase(tNTRunGame);
      this.resettingPhase = new ResettingPhase(tNTRunGame);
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
