package ro.fr33styler.arcade.game.splegg.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.phase.SpleggPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class SpleggLifecycle implements Lifecycle {
   private final Phase a;
   private final Phase b;
   private final Phase c;
   private final Phase d;

   public SpleggLifecycle(SpleggGame var1) {
      this.a = new WaitingPhase(var1);
      this.b = new SpleggPlayingPhase(var1);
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
