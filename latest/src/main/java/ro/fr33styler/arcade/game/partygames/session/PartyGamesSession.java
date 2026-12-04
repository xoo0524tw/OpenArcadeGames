package ro.fr33styler.arcade.game.partygames.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeam;

import java.util.Collection;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class PartyGamesSession extends BaseSession {
   private final PartyGamesGame a;

   public PartyGamesSession(PartyGamesGame var1) {
      super(var1);
      this.a = var1;
   }

   public PartyGamesGame a() {
      return this.a;
   }

   @Override
   public void addPlayer(User var1) {
      this.a(var1, var1x -> {
         PartyGamesGamer var2 = new PartyGamesGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.e().be());
         var2.a(this.a.getMap().b());
         return var2;
      });
   }

   @Override
   public Result canPlay(UUID var1, Collection<UUID> var2) {
      return this.a.x().isEmpty() ? new Result(false, "&cYou must set party games before joining!") : super.canPlay(var1, var2);
   }

   @Override
   public Result canSpectate(UUID var1) {
      return this.a.getPhase() != this.a.getPhaseLifecycle().getPlaying() ? new Result(false, this.a.e().J()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User var1) {
      if (var1.getGamer() instanceof PartyGamesGamer var2) {
         PartyGamesGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   @Override
   public void addSpectator(User var1) {
      this.a(var1, var1x -> {
         PartyGamesGamer var2 = new PartyGamesGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.v().b().b());
         var2.a(this.a.v().c());
         var2.b(true);
         var2.h().e(true);
         this.a.i().a(var2.p());
         this.a.s().addPlayer(var1x.toPlayer());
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
         PartyGamesGamer var3 = new PartyGamesGamer(this.a, var2);
         this.a.getGamers().a(var3);
         var3.a(this.a.v().b().b());
         var3.a(this.a.v().c());
         var3.a(true);
         this.a.E().add(var3);
         this.a.getManager().getSessions().e().remove(var2.getUUID());
         ((PartyGamesTeam)this.a.D().remove(var2.getUUID())).a(var3);
         this.a.s().addPlayer(var1.toPlayer());
         return var3;
      });
   }
}
