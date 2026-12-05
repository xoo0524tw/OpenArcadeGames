package ro.fr33styler.arcade.game.splegg.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class SpleggSession extends BaseSession {
   private final SpleggGame game;

   public SpleggSession(SpleggGame game2) {
      super(game2);
      this.game = game2;
   }

   public SpleggGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.a(user, defaultUser -> {
         SpleggGamer spleggGamer = new SpleggGamer(this.game, defaultUser);
         this.game.getGamers().a(spleggGamer);
         spleggGamer.a(this.game.getMessages().getStart());
         spleggGamer.a(this.game.getMap().getLobby());
         return spleggGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof SpleggGamer var2) {
         SpleggGame spleggGame = var2.getGame();
         if (spleggGame.getPhase() != spleggGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, spleggGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.a(user, defaultUser -> {
         SpleggGamer spleggGamer = new SpleggGamer(this.game, defaultUser);
         this.game.getGamers().a(spleggGamer);
         spleggGamer.a(this.game.getMap().getSpectator());
         spleggGamer.b(true);
         spleggGamer.getSpectatorOptions().e(true);
         this.game.getSpectatorTeam().addEntry(spleggGamer.getName());
         return spleggGamer;
      });
   }
}
