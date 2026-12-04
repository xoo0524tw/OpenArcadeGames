package ro.fr33styler.arcade.game.prophunt.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.phase.PropHuntPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class PropHuntLifecycle implements Lifecycle {
   private final Phase a;
   private final Phase b;
   private final Phase c;
   private final Phase d;

   public PropHuntLifecycle(PropHuntGame var1) {
      this.a = new WaitingPhase(var1);
      this.b = new PropHuntPlayingPhase(var1);
      this.c = new EndingPhase(var1);
      this.d = new ResettingPhase(var1);
   }

   public Phase getWaiting() {
      return this.a;
   }

   public Phase getPlaying() {
      return this.b;
   }

   public Phase getEnding() {
      return this.c;
   }

   public Phase getResetting() {
      return this.d;
   }
}
