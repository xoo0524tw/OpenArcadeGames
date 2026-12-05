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
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public TempleRunLifecycle(TempleRunGame templeRunGame) {
      this.phase = new WaitingPhase(templeRunGame);
      this.phase2 = new TempleRunPlayingPhase(templeRunGame);
      this.phase3 = new EndingPhase(templeRunGame);
      this.phase4 = new ResettingPhase(templeRunGame);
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
