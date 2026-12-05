package ro.fr33styler.arcade.game.bomblobbers.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class BombLobbersSession extends BaseSession {
   private final BombLobbersGame game;

   public BombLobbersSession(BombLobbersGame game2) {
      super(game2);
      this.game = game2;
   }

   public BombLobbersGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.joinGamer(user, defaultUser -> {
         BombLobbersGamer bombLobbersGamer = new BombLobbersGamer(this.game, defaultUser);
         this.game.getGamers().add(bombLobbersGamer);
         bombLobbersGamer.sendMessages(this.game.getMessages().getStart());
         bombLobbersGamer.teleport(this.game.getMap().getLobby());
         return bombLobbersGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof BombLobbersGamer var2) {
         BombLobbersGame bombLobbersGame = var2.getGame();
         if (bombLobbersGame.getPhase() != bombLobbersGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, bombLobbersGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.joinGamer(user, defaultUser -> {
         BombLobbersGamer bombLobbersGamer = new BombLobbersGamer(this.game, defaultUser);
         this.game.getGamers().add(bombLobbersGamer);
         bombLobbersGamer.teleport(this.game.getMap().getSpectator());
         bombLobbersGamer.setSpectator(true);
         bombLobbersGamer.getSpectatorOptions().setExternal(true);
         this.game.getSpectatorTeam().addEntry(bombLobbersGamer.getName());
         return bombLobbersGamer;
      });
   }
}
