package ro.fr33styler.arcade.game.tnttag.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class TNTTagSession extends BaseSession {
   private final TNTTagGame game;

   public TNTTagSession(TNTTagGame game2) {
      super(game2);
      this.game = game2;
   }

   public TNTTagGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.joinGamer(user, defaultUser -> {
         TNTTagGamer tNTTagGamer = new TNTTagGamer(this.game, defaultUser);
         this.game.getGamers().add(tNTTagGamer);
         tNTTagGamer.sendMessages(this.game.getMessages().getStart());
         tNTTagGamer.teleport(this.game.getMap().getLobby());
         return tNTTagGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof TNTTagGamer var2) {
         TNTTagGame tNTTagGame = var2.getGame();
         if (tNTTagGame.getPhase() != tNTTagGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, tNTTagGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.joinGamer(user, defaultUser -> {
         TNTTagGamer tNTTagGamer = new TNTTagGamer(this.game, defaultUser);
         this.game.getGamers().add(tNTTagGamer);
         tNTTagGamer.teleport(this.game.getMap().getSpectator());
         tNTTagGamer.setSpectator(true);
         tNTTagGamer.getSpectatorOptions().setExternal(true);
         this.game.getSpectatorTeam().addEntry(tNTTagGamer.getName());
         return tNTTagGamer;
      });
   }
}
