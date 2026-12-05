package ro.fr33styler.arcade.game.quake.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.phase.QuakePlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class QuakeLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public QuakeLifecycle(QuakeGame quakeGame) {
      this.phase = new WaitingPhase(quakeGame);
      this.playingPhase = new QuakePlayingPhase(quakeGame);
      this.endingPhase = new EndingPhase(quakeGame);
      this.resettingPhase = new ResettingPhase(quakeGame);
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
