package ro.fr33styler.arcade.game.tntrun.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.player.TNTRunGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class TNTRunSession extends BaseSession {
   private final TNTRunGame game;

   public TNTRunSession(TNTRunGame game2) {
      super(game2);
      this.game = game2;
   }

   public TNTRunGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.joinGamer(user, defaultUser -> {
         TNTRunGamer tNTRunGamer = new TNTRunGamer(this.game, defaultUser);
         this.game.getGamers().add(tNTRunGamer);
         tNTRunGamer.sendMessages(this.game.getMessages().getStart());
         tNTRunGamer.teleport(this.game.getMap().getLobby());
         return tNTRunGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof TNTRunGamer var2) {
         TNTRunGame tNTRunGame = var2.getGame();
         if (tNTRunGame.getPhase() != tNTRunGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, tNTRunGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.joinGamer(user, defaultUser -> {
         TNTRunGamer tNTRunGamer = new TNTRunGamer(this.game, defaultUser);
         this.game.getGamers().add(tNTRunGamer);
         tNTRunGamer.teleport(this.game.getMap().getSpectator());
         tNTRunGamer.setSpectator(true);
         tNTRunGamer.getSpectatorOptions().setExternal(true);
         this.game.getSpectatorTeam().addEntry(tNTRunGamer.getName());
         return tNTRunGamer;
      });
   }
}
