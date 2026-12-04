package ro.fr33styler.arcade.game.miniwalls.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class MiniWallsSession extends BaseSession {
   private final MiniWallsGame a;

   public MiniWallsSession(MiniWallsGame var1) {
      super(var1);
      this.a = var1;
   }

   public MiniWallsGame a() {
      return this.a;
   }

   @Override
   public void addPlayer(User var1) {
      this.a(var1, var1x -> {
         MiniWallsGamer var2 = new MiniWallsGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.e().bA());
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
      if (var1.getGamer() instanceof MiniWallsGamer var2) {
         MiniWallsGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   @Override
   public void addSpectator(User var1) {
      this.a(var1, var1x -> {
         MiniWallsGamer var2 = new MiniWallsGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.getMap().f());
         var2.b(true);
         var2.h().e(true);
         this.a.i().a(var2.p());
         return var2;
      });
   }

   @Override
   public Result canRejoin(UUID var1) {
      return this.canSpectate(var1);
   }

   @Override
   public Result canRejoin(User var1) {
      return this.canSpectate(var1);
   }

   @Override
   public void addRejoin(User var1) {
      this.a(var1, var2 -> {
         MiniWallsGamer var3 = new MiniWallsGamer(this.a, var2);
         this.a.getGamers().a(var3);
         var3.a(this.a.getMap().f());
         var3.a(true);

         for (int var4 = 0; var4 < this.a.C().length; var4++) {
            if (this.a.C()[var4].getUUID().equals(var1.getUUID())) {
               this.a.C()[var4] = var3;
               break;
            }
         }

         this.a.getManager().getSessions().e().remove(var2.getUUID());
         ((MiniWallsTeam)this.a.A().remove(var2.getUUID())).a(var3);
         var3.k(3);
         var3.c(12);
         return var3;
      });
   }
}
