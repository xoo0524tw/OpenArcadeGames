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
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public BombLobbersLifecycle(BombLobbersGame bombLobbersGame) {
      this.phase = new WaitingPhase(bombLobbersGame);
      this.playingPhase = new BombLobbersPlayingPhase(bombLobbersGame);
      this.endingPhase = new EndingPhase(bombLobbersGame);
      this.resettingPhase = new ResettingPhase(bombLobbersGame);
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
