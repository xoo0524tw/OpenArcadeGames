package ro.fr33styler.arcade.game.bomblobbers.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.phase.BombLobbersPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class BombLobbersLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public BombLobbersLifecycle(BombLobbersGame bombLobbersGame) {
      this.phase = new WaitingPhase(bombLobbersGame);
      this.phase2 = new BombLobbersPlayingPhase(bombLobbersGame);
      this.phase3 = new EndingPhase(bombLobbersGame);
      this.phase4 = new ResettingPhase(bombLobbersGame);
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
