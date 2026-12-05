package ro.fr33styler.arcade.game.prophunt.session;

import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class PropHuntSession extends BaseSession {
   private final PropHuntGame game;

   public PropHuntSession(PropHuntGame game2) {
      super(game2);
      this.game = game2;
   }

   public PropHuntGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.a(user, defaultUser -> {
         PropHuntGamer propHuntGamer = new PropHuntGamer(this.game, defaultUser);
         this.game.getGamers().a(propHuntGamer);
         propHuntGamer.a(this.game.getMap().getLobby());
         return propHuntGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof PropHuntGamer var2) {
         PropHuntGame propHuntGame = var2.getGame();
         if (propHuntGame.getPhase() != propHuntGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, propHuntGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.a(user, defaultUser -> {
         PropHuntGamer propHuntGamer = new PropHuntGamer(this.game, defaultUser);
         this.game.getGamers().a(propHuntGamer);
         propHuntGamer.a(this.game.getMap().getSpectator());
         propHuntGamer.b(true);
         propHuntGamer.getSpectatorOptions().e(true);
         this.game.getSpectatorTeam().addEntry(propHuntGamer.getName());

         for (PropHuntGamer propHuntGamer2 : this.game.getTeam4().getList()) {
            PlayerVisibility.b(this.game.getEngine().getPlugin(), propHuntGamer2.toPlayer(), this.game.getGamers());
         }

         return propHuntGamer;
      });
   }
}
