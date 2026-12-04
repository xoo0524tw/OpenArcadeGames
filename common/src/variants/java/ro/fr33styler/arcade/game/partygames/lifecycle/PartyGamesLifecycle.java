package ro.fr33styler.arcade.game.partygames.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.phase.PartyGamesEndingPhase;
import ro.fr33styler.arcade.game.partygames.phase.PartyGamesPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class PartyGamesLifecycle implements Lifecycle {
   private final Phase a;
   private final Phase b;
   private final Phase c;
   private final Phase d;

   public PartyGamesLifecycle(PartyGamesGame var1) {
      this.a = new WaitingPhase(var1);
      this.b = new PartyGamesPlayingPhase(var1);
      this.c = new PartyGamesEndingPhase(var1);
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
