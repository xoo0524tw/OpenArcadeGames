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
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public PartyGamesLifecycle(PartyGamesGame partyGamesGame) {
      this.phase = new WaitingPhase(partyGamesGame);
      this.playingPhase = new PartyGamesPlayingPhase(partyGamesGame);
      this.endingPhase = new PartyGamesEndingPhase(partyGamesGame);
      this.resettingPhase = new ResettingPhase(partyGamesGame);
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
