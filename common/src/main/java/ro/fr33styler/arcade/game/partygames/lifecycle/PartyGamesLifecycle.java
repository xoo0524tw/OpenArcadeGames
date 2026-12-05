package ro.fr33styler.arcade.game.partygames.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.engine.game.phase.WaitingPhase;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.phase.PartyGamesEndingPhase;
import ro.fr33styler.arcade.game.partygames.phase.PartyGamesPlayingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class PartyGamesLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public PartyGamesLifecycle(PartyGamesGame partyGamesGame) {
      this.phase = new WaitingPhase(partyGamesGame);
      this.phase2 = new PartyGamesPlayingPhase(partyGamesGame);
      this.phase3 = new PartyGamesEndingPhase(partyGamesGame);
      this.phase4 = new ResettingPhase(partyGamesGame);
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
