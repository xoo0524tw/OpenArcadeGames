package ro.fr33styler.arcade.game.prophunt.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.phase.PropHuntPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class PropHuntLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public PropHuntLifecycle(PropHuntGame propHuntGame) {
      this.phase = new WaitingPhase(propHuntGame);
      this.phase2 = new PropHuntPlayingPhase(propHuntGame);
      this.phase3 = new EndingPhase(propHuntGame);
      this.phase4 = new ResettingPhase(propHuntGame);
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
