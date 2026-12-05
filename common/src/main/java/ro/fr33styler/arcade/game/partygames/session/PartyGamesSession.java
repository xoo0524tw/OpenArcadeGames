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
   private final PartyGamesGame game;

   public PartyGamesSession(PartyGamesGame game2) {
      super(game2);
      this.game = game2;
   }

   public PartyGamesGame getGame() {
      return this.game;
   }

   @Override
   public void addPlayer(User user) {
      this.joinGamer(user, defaultUser -> {
         PartyGamesGamer partyGamesGamer = new PartyGamesGamer(this.game, defaultUser);
         this.game.getGamers().add(partyGamesGamer);
         partyGamesGamer.sendMessages(this.game.getMessages().getStart());
         partyGamesGamer.teleport(this.game.getMap().getLobby());
         return partyGamesGamer;
      });
   }

   @Override
   public Result canPlay(UUID uuid, Collection<UUID> collection) {
      return this.game.getRoundQueue().isEmpty() ? new Result(false, "&cYou must set party games before joining!") : super.canPlay(uuid, collection);
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof PartyGamesGamer var2) {
         PartyGamesGame partyGamesGame = var2.getGame();
         if (partyGamesGame.getPhase() != partyGamesGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, partyGamesGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      this.joinGamer(user, defaultUser -> {
         PartyGamesGamer partyGamesGamer = new PartyGamesGamer(this.game, defaultUser);
         this.game.getGamers().add(partyGamesGamer);
         partyGamesGamer.teleport(this.game.getCurrentRound().getRoundMap().getSpectator());
         partyGamesGamer.setGamer(this.game.getCurrentRound().createRoundGamer());
         partyGamesGamer.setSpectator(true);
         partyGamesGamer.getSpectatorOptions().setExternal(true);
         this.game.getSpectatorTeam().addEntry(partyGamesGamer.getName());
         this.game.getBossBar().addPlayer(defaultUser.toPlayer());
         return partyGamesGamer;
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
         PartyGamesGamer partyGamesGamer = new PartyGamesGamer(this.game, defaultUser);
         this.game.getGamers().add(partyGamesGamer);
         partyGamesGamer.teleport(this.game.getCurrentRound().getRoundMap().getSpectator());
         partyGamesGamer.setGamer(this.game.getCurrentRound().createRoundGamer());
         partyGamesGamer.setTemporarySpectator(true);
         this.game.getStandings().add(partyGamesGamer);
         this.game.getManager().getSessions().getRejoinGames().remove(defaultUser.getUUID());
         ((PartyGamesTeam)this.game.getPlayerTeams().remove(defaultUser.getUUID())).restoreTo(partyGamesGamer);
         this.game.getBossBar().addPlayer(user.toPlayer());
         return partyGamesGamer;
      });
   }
}
