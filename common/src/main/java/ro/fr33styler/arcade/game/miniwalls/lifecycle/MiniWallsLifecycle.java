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
   private final Phase phase2;
   private final Phase phase3;
   private final Phase phase4;

   public MiniWallsLifecycle(MiniWallsGame miniWallsGame) {
      this.phase = new MiniWallsWaitingPhase(miniWallsGame);
      this.phase2 = new MiniWallsPlayingPhase(miniWallsGame);
      this.phase3 = new EndingPhase(miniWallsGame);
      this.phase4 = new ResettingPhase(miniWallsGame);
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
