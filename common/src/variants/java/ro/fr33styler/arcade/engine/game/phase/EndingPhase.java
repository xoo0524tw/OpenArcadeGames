package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;

import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class EndingPhase implements Phase {
   protected int a;
   private final AbstractGame b;

   public EndingPhase(AbstractGame var1) {
      this.b = var1;
   }

   public PhaseType getType() {
      return PhaseType.ENDING;
   }

   public String getName() {
      return this.b.e().h();
   }

   public void start() {
      this.a = this.b.AAsBlockPartySettings().d();

      for (BaseGamer var2 : this.b.getGamers()) {
         if (var2.f()) {
            var2.toPlayer().closeInventory();
         } else {
            var2.b(true);
            var2.h().d(false);
         }

         var2.b().a(0, null, null);
      }
   }

   public void stop() {
      if (!UserNonceMarkerProbe.a(this.b.j().getPlugin())) {
         this.b.b().clear();
      }

      this.b.getGamers().leaveAll();
      if (this.b.getPhase() == this) {
         this.b.c().a();
         if (this.b.b().isEmpty()) {
            this.b.a(this.b.getPhaseLifecycle().getWaiting());
         } else {
            this.b.a(this.b.getPhaseLifecycle().getResetting());
         }
      }
   }

   public String getVariable(String var1) {
      return var1.equals("phase") ? this.b.e().h() : null;
   }

   protected void a() {
      for (Gamer var2 : this.b.getGamers()) {
         Fireworks.a(var2.toPlayer().getEyeLocation());
      }
   }

   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         if (this.a > 0) {
            if (this.a % 2 == 0) {
               this.a();
            }

            this.a--;
         } else {
            this.stop();
         }
      }
   }
}
