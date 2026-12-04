package ro.fr33styler.arcade.game.bomblobbers.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class BombLobbersSession extends BaseSession {
   private final BombLobbersGame a;

   public BombLobbersSession(BombLobbersGame var1) {
      super(var1);
      this.a = var1;
   }

   public BombLobbersGame a() {
      return this.a;
   }

   @Override
   public void addPlayer(User var1) {
      this.a(var1, var1x -> {
         BombLobbersGamer var2 = new BombLobbersGamer(this.a, var1x);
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
      if (var1.getGamer() instanceof BombLobbersGamer var2) {
         BombLobbersGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   @Override
   public void addSpectator(User var1) {
      this.a(var1, var1x -> {
         BombLobbersGamer var2 = new BombLobbersGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.getMap().e());
         var2.b(true);
         var2.h().e(true);
         this.a.i().a(var2.p());
         return var2;
      });
   }
}
