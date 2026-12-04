package ro.fr33styler.arcade.game.tnttag.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class TNTTagSession extends BaseSession {
   private final TNTTagGame a;

   public TNTTagSession(TNTTagGame var1) {
      super(var1);
      this.a = var1;
   }

   public TNTTagGame a() {
      return this.a;
   }

   @Override
   public void addPlayer(User var1) {
      this.a(var1, var1x -> {
         TNTTagGamer var2 = new TNTTagGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.e().au());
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
      if (var1.getGamer() instanceof TNTTagGamer var2) {
         TNTTagGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   @Override
   public void addSpectator(User var1) {
      this.a(var1, var1x -> {
         TNTTagGamer var2 = new TNTTagGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.getMap().g());
         var2.b(true);
         var2.h().e(true);
         this.a.i().a(var2.p());
         return var2;
      });
   }
}
