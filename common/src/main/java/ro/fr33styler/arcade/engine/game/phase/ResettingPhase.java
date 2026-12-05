package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.game.AbstractGame;

import org.bukkit.block.BlockState;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class ResettingPhase implements Phase {
   private int a;
   private final AbstractGame game;

   public ResettingPhase(AbstractGame game2) {
      this.game = game2;
   }

   public PhaseType getType() {
      return PhaseType.RESETTING;
   }

   public String getName() {
      return this.game.getMessages().getGamePhaseResetting();
   }

   public void start() {
      this.a = this.game.getSettings().getRollbackSize();
      int index = this.game.getSettings().getRollbackMaxTimeInSeconds();
      if (this.game.getSettings().hasRollbackMaxTime() && this.a(this.game, this.a, index)) {
         this.a = this.game.getRollbackQueue().size() / (index * 4);
      }
   }

   private boolean a(AbstractGame abstractGame, int index, int index2) {
      return abstractGame.getRollbackQueue().size() / (index * 4) > index2;
   }

   public void stop() {
      while (!this.game.getRollbackQueue().isEmpty()) {
         ((BlockState)this.game.getRollbackQueue().removeLast()).update(true, false);
      }

      this.game.setPhase(this.game.getPhaseLifecycle().getWaiting());
   }

   public void onTick(long longVal) {
      if (longVal % 5L == 0L) {
         for (int index = 0; index <= this.a; index++) {
            if (this.game.getRollbackQueue().isEmpty()) {
               this.game.setPhase(this.game.getPhaseLifecycle().getWaiting());
               break;
            }

            ((BlockState)this.game.getRollbackQueue().removeLast()).update(true, false);
         }
      }
   }
}
