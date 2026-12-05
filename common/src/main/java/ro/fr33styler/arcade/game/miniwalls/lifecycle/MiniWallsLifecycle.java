package ro.fr33styler.arcade.game.miniwalls.lifecycle;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.game.phase.ResettingPhase;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.phase.MiniWallsPlayingPhase;
import ro.fr33styler.arcade.game.miniwalls.phase.MiniWallsWaitingPhase;

import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public class MiniWallsLifecycle implements Lifecycle {
   private final Phase phase;
   private final Phase playingPhase;
   private final Phase endingPhase;
   private final Phase resettingPhase;

   public MiniWallsLifecycle(MiniWallsGame miniWallsGame) {
      this.phase = new MiniWallsWaitingPhase(miniWallsGame);
      this.playingPhase = new MiniWallsPlayingPhase(miniWallsGame);
      this.endingPhase = new EndingPhase(miniWallsGame);
      this.resettingPhase = new ResettingPhase(miniWallsGame);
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
