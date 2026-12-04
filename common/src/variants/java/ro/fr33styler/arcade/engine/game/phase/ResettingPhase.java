package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.game.AbstractGame;

import org.bukkit.block.BlockState;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class ResettingPhase implements Phase {
   private int a;
   private final AbstractGame b;

   public ResettingPhase(AbstractGame var1) {
      this.b = var1;
   }

   public PhaseType getType() {
      return PhaseType.RESETTING;
   }

   public String getName() {
      return this.b.e().i();
   }

   public void start() {
      this.a = this.b.AAsBlockPartySettings().e();
      int var1 = this.b.AAsBlockPartySettings().g();
      if (this.b.AAsBlockPartySettings().f() && this.a(this.b, this.a, var1)) {
         this.a = this.b.b().size() / (var1 * 4);
      }
   }

   private boolean a(AbstractGame var1, int var2, int var3) {
      return var1.b().size() / (var2 * 4) > var3;
   }

   public void stop() {
      while (!this.b.b().isEmpty()) {
         ((BlockState)this.b.b().removeLast()).update(true, false);
      }

      this.b.a(this.b.getPhaseLifecycle().getWaiting());
   }

   public void onTick(long var1) {
      if (var1 % 5L == 0L) {
         for (int var3 = 0; var3 <= this.a; var3++) {
            if (this.b.b().isEmpty()) {
               this.b.a(this.b.getPhaseLifecycle().getWaiting());
               break;
            }

            ((BlockState)this.b.b().removeLast()).update(true, false);
         }
      }
   }
}
