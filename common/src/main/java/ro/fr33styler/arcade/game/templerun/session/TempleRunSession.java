package ro.fr33styler.arcade.game.templerun.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class TempleRunSession extends BaseSession {
   private final TempleRunGame game;

   public TempleRunSession(TempleRunGame game2) {
      super(game2);
      this.game = game2;
   }

   public TempleRunGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.a(user, defaultUser -> {
         TempleRunGamer templeRunGamer = new TempleRunGamer(this.game, defaultUser);
         this.game.getGamers().a(templeRunGamer);
         templeRunGamer.a(this.game.getMessages().getStart());
         templeRunGamer.a(this.game.getMap().getLobby());
         return templeRunGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof TempleRunGamer var2) {
         TempleRunGame templeRunGame = var2.getGame();
         if (templeRunGame.getPhase() != templeRunGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, templeRunGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.a(user, defaultUser -> {
         TempleRunGamer templeRunGamer = new TempleRunGamer(this.game, defaultUser);
         this.game.getGamers().a(templeRunGamer);
         templeRunGamer.a(this.game.getMap().getSpectator());
         templeRunGamer.b(true);
         templeRunGamer.getSpectatorOptions().e(true);
         this.game.getSpectatorTeam().addEntry(templeRunGamer.getName());
         return templeRunGamer;
      });
   }
}
