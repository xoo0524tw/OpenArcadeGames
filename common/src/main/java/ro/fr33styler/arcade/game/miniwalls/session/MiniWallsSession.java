package ro.fr33styler.arcade.game.miniwalls.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class MiniWallsSession extends BaseSession {
   private final MiniWallsGame game;

   public MiniWallsSession(MiniWallsGame game2) {
      super(game2);
      this.game = game2;
   }

   public MiniWallsGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.a(user, defaultUser -> {
         MiniWallsGamer miniWallsGamer = new MiniWallsGamer(this.game, defaultUser);
         this.game.getGamers().a(miniWallsGamer);
         miniWallsGamer.a(this.game.getMessages().getStart());
         miniWallsGamer.a(this.game.getMap().getLobby());
         return miniWallsGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof MiniWallsGamer var2) {
         MiniWallsGame miniWallsGame = var2.getGame();
         if (miniWallsGame.getPhase() != miniWallsGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, miniWallsGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.a(user, defaultUser -> {
         MiniWallsGamer miniWallsGamer = new MiniWallsGamer(this.game, defaultUser);
         this.game.getGamers().a(miniWallsGamer);
         miniWallsGamer.a(this.game.getMap().getSpectator());
         miniWallsGamer.b(true);
         miniWallsGamer.getSpectatorOptions().e(true);
         this.game.getSpectatorTeam().addEntry(miniWallsGamer.getName());
         return miniWallsGamer;
      });
   }

   @Override
   public Result canRejoin(UUID uuid) {
      return this.canSpectate(uuid);
   }

   @Override
   public Result canRejoin(User user) {
      return this.canSpectate(user);
   }

   @Override
   public void addRejoin(User user) {
      this.a(user, defaultUser -> {
         MiniWallsGamer miniWallsGamer = new MiniWallsGamer(this.game, defaultUser);
         this.game.getGamers().a(miniWallsGamer);
         miniWallsGamer.a(this.game.getMap().getSpectator());
         miniWallsGamer.a(true);

         for (int index = 0; index < this.game.getGamers4().length; index++) {
            if (this.game.getGamers4()[index].getUUID().equals(user.getUUID())) {
               this.game.getGamers4()[index] = miniWallsGamer;
               break;
            }
         }

         this.game.getManager().getSessions().e().remove(defaultUser.getUUID());
         ((MiniWallsTeam)this.game.A().remove(defaultUser.getUUID())).a(miniWallsGamer);
         miniWallsGamer.k(3);
         miniWallsGamer.c(12);
         return miniWallsGamer;
      });
   }
}
