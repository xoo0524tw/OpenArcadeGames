package ro.fr33styler.arcade.game.splegg.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class SpleggSession extends BaseSession {
   private final SpleggGame a;

   public SpleggSession(SpleggGame var1) {
      super(var1);
      this.a = var1;
   }

   public SpleggGame a() {
      return this.a;
   }

   @Override
   public void addPlayer(User var1) {
      this.a(var1, var1x -> {
         SpleggGamer var2 = new SpleggGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.e().ar());
         var2.a(this.a.getMap().b());
         return var2;
      });
   }

   @Override
   public Result canSpectate(UUID var1) {
      return this.a.getPhase() != this.a.getPhaseLifecycle().getPlaying() ? new Result(false, this.a.e().J()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User var1) {
      if (var1.getGamer() instanceof SpleggGamer var2) {
         SpleggGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   @Override
   public void addSpectator(User var1) {
      this.a(var1, var1x -> {
         SpleggGamer var2 = new SpleggGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.getMap().f());
         var2.b(true);
         var2.h().e(true);
         this.a.i().a(var2.p());
         return var2;
      });
   }
}
