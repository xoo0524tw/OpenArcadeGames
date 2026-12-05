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
      this.joinGamer(user, defaultUser -> {
         MiniWallsGamer miniWallsGamer = new MiniWallsGamer(this.game, defaultUser);
         this.game.getGamers().add(miniWallsGamer);
         miniWallsGamer.sendMessages(this.game.getMessages().getStart());
         miniWallsGamer.teleport(this.game.getMap().getLobby());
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
         if (miniWallsGame.getPhase() != miniWallsGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, miniWallsGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.joinGamer(user, defaultUser -> {
         MiniWallsGamer miniWallsGamer = new MiniWallsGamer(this.game, defaultUser);
         this.game.getGamers().add(miniWallsGamer);
         miniWallsGamer.teleport(this.game.getMap().getSpectator());
         miniWallsGamer.setSpectator(true);
         miniWallsGamer.getSpectatorOptions().setExternal(true);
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
      this.joinGamer(user, defaultUser -> {
         MiniWallsGamer miniWallsGamer = new MiniWallsGamer(this.game, defaultUser);
         this.game.getGamers().add(miniWallsGamer);
         miniWallsGamer.teleport(this.game.getMap().getSpectator());
         miniWallsGamer.setTemporarySpectator(true);

         for (int index = 0; index < this.game.getStandings().length; index++) {
            if (this.game.getStandings()[index].getUUID().equals(user.getUUID())) {
               this.game.getStandings()[index] = miniWallsGamer;
               break;
            }
         }

         this.game.getManager().getSessions().getRejoinGames().remove(defaultUser.getUUID());
         ((MiniWallsTeam)this.game.getDisconnectedPlayers().remove(defaultUser.getUUID())).restoreTo(miniWallsGamer);
         miniWallsGamer.populateKitHotbar(3);
         miniWallsGamer.setRespawnTimer(12);
         return miniWallsGamer;
      });
   }
}
