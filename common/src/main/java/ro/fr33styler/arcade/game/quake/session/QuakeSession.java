package ro.fr33styler.arcade.game.quake.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class QuakeSession extends BaseSession {
   private final QuakeGame game;

   public QuakeSession(QuakeGame game2) {
      super(game2);
      this.game = game2;
   }

   public QuakeGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.a(user, defaultUser -> {
         QuakeGamer quakeGamer = new QuakeGamer(this.game, defaultUser);
         this.game.getGamers().a(quakeGamer);
         quakeGamer.a(this.game.getMessages().getStart());
         quakeGamer.a(this.game.getMap().getLobby());
         return quakeGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof QuakeGamer var2) {
         QuakeGame quakeGame = var2.getGame();
         if (quakeGame.getPhase() != quakeGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, quakeGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.a(user, defaultUser -> {
         QuakeGamer quakeGamer = new QuakeGamer(this.game, defaultUser);
         this.game.getGamers().a(quakeGamer);
         quakeGamer.a(this.game.getMap().getSpectator());
         quakeGamer.b(true);
         quakeGamer.getSpectatorOptions().e(true);
         this.game.getSpectatorTeam().addEntry(quakeGamer.getName());
         return quakeGamer;
      });
   }
}
