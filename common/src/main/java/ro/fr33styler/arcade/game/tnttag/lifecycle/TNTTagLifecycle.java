package ro.fr33styler.arcade.game.tnttag.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.phase.TNTTagPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class TNTTagLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public TNTTagLifecycle(TNTTagGame tNTTagGame) {
      this.phase = new WaitingPhase(tNTTagGame);
      this.phase2 = new TNTTagPlayingPhase(tNTTagGame);
      this.phase3 = new EndingPhase(tNTTagGame);
      this.phase4 = new ResettingPhase(tNTTagGame);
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
