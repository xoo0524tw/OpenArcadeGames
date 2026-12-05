package ro.fr33styler.arcade.game.templerun.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.phase.TempleRunPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class TempleRunLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public TempleRunLifecycle(TempleRunGame templeRunGame) {
      this.phase = new WaitingPhase(templeRunGame);
      this.playingPhase = new TempleRunPlayingPhase(templeRunGame);
      this.endingPhase = new EndingPhase(templeRunGame);
      this.resettingPhase = new ResettingPhase(templeRunGame);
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
