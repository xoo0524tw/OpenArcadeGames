package ro.fr33styler.arcade.engine.session.request;

import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.List;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.player.User;

public enum SessionRequestType {
   PLAY(Session::canPlay, Session::canPlay, Session::addPlayer),
   PLAY_STARTED(Session::canPlayStarted, Session::canPlayStarted, Session::addPlayerStarted),
   SPECTATE((var0, var1, var2) -> var0.canSpectate(var1), Session::canSpectate, Session::addSpectator),
   REJOIN((var0, var1, var2) -> var0.canRejoin(var1), Session::canRejoin, Session::addRejoin);

   private final PartySessionResponse partySessionResponse;
   private final PlayerSessionResponse playerSessionResponse;
   private final SessionJoinHandler sessionJoinHandler;
   private static final SessionRequestType[] VALUES = values();

   SessionRequestType(PartySessionResponse partySessionResponse2, PlayerSessionResponse playerSessionResponse2, SessionJoinHandler sessionJoinHandler2) {
      this.partySessionResponse = partySessionResponse2;
      this.playerSessionResponse = playerSessionResponse2;
      this.sessionJoinHandler = sessionJoinHandler2;
   }

   public Result canJoinParty(Session session, UUID uuid, List<UUID> list) {
      return this.partySessionResponse.response(session, uuid, list);
   }

   public Result canJoinPlayer(Session session, User user) {
      return this.playerSessionResponse.response(session, user);
   }

   public void join(Session session, DefaultUser defaultUser) {
      this.sessionJoinHandler.join(session, defaultUser);
   }
}
