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

   private final PartySessionResponse e;
   private final PlayerSessionResponse f;
   private final SessionJoinHandler g;
   private static final SessionRequestType[] h = new SessionRequestType[]{PLAY, PLAY_STARTED, SPECTATE, REJOIN};

   SessionRequestType(PartySessionResponse var3, PlayerSessionResponse var4, SessionJoinHandler var5) {
      this.e = var3;
      this.f = var4;
      this.g = var5;
   }

   public Result a(Session var1, UUID var2, List<UUID> var3) {
      return this.e.response(var1, var2, var3);
   }

   public Result a(Session var1, User var2) {
      return this.f.response(var1, var2);
   }

   public void a(Session var1, DefaultUser var2) {
      this.g.join(var1, var2);
   }
}
