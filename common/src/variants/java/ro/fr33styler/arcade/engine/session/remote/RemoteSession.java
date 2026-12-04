package ro.fr33styler.arcade.engine.session.remote;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.network.gameserver.ServerConnection;
import ro.fr33styler.arcade.engine.network.protocol.request.NetworkJoinRequest;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.RemoteSessionStatus;
import ro.fr33styler.arcade.engine.session.request.SessionRequestType;
import ro.fr33styler.arcade.support.compression.Compression;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.game.session.Status;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.player.User;

public class RemoteSession implements Session {
   private final String a;
   private final Status b;
   private final Result c;
   private final Result d;
   private final Result e;
   private final Result f;
   private ServerConnection g;
   private AbstractGameManager h;

   public RemoteSession(String var1, Result var2, Result var3, Result var4, Result var5, RemoteSessionStatus var6) {
      this.a = var1;
      this.c = var2;
      this.d = var3;
      this.e = var4;
      this.f = var5;
      this.b = var6;
   }

   public void a(ServerConnection var1, AbstractGameManager var2) {
      this.g = var1;
      this.h = var2;
   }

   public String getId() {
      return this.a;
   }

   public Status getStatus() {
      return this.b;
   }

   public Result canPlay(UUID var1, Collection<UUID> var2) {
      return this.b.players() + var2.size() + 1 > this.b.maximumPlayers() ? new Result(false, this.h.F().H()) : this.c;
   }

   public Result canPlay(User var1) {
      if (var1.getGamer() instanceof BaseGamer var2 && !var2.g()) {
         return new Result(false, var2.getGame().e().F());
      } else {
         Party var4 = var1.getParty();
         if (var4 != null) {
            return !var4.getLeader().equals(var1.getUUID()) ? new Result(false, this.h.d().g().M()) : this.canPlay(var1.getUUID(), var4.getMembers());
         } else {
            return this.canPlay(var1.getUUID(), List.of());
         }
      }
   }

   public void addPlayer(User var1) {
      this.b(var1, SessionRequestType.PLAY);
   }

   public Result canPlayStarted(UUID var1, Collection<UUID> var2) {
      return this.b.players() + var2.size() + 1 > this.b.maximumPlayers() ? new Result(false, this.h.F().H()) : this.d;
   }

   public Result canPlayStarted(User var1) {
      if (var1.getGamer() instanceof BaseGamer var2 && !var2.g()) {
         return new Result(false, var2.getGame().e().F());
      } else {
         Party var4 = var1.getParty();
         if (var4 != null) {
            return !var4.getLeader().equals(var1.getUUID()) ? new Result(false, this.h.d().g().M()) : this.canPlay(var1.getUUID(), var4.getMembers());
         } else {
            return this.canPlay(var1.getUUID(), List.of());
         }
      }
   }

   public void addPlayerStarted(User var1) {
      this.b(var1, SessionRequestType.PLAY_STARTED);
   }

   public Result canSpectate(UUID var1) {
      return this.e;
   }

   public Result canSpectate(User var1) {
      if (var1.getGamer() instanceof BaseGamer var2) {
         AbstractGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   public void addSpectator(User var1) {
      this.b(var1, SessionRequestType.SPECTATE);
   }

   public Result canRejoin(UUID var1) {
      return this.f;
   }

   public Result canRejoin(User var1) {
      if (var1.getGamer() instanceof BaseGamer var2) {
         AbstractGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canRejoin(var1.getUUID());
   }

   public void addRejoin(User var1) {
      this.b(var1, SessionRequestType.REJOIN);
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "id" -> this.a;
         case "server_name" -> this.g.a();
         case "display_name" -> this.h.F().a();
         default -> this.b.getVariable(var1);
      };
   }

   private NetworkJoinRequest a(User var1, SessionRequestType var2) {
      NetworkJoinRequest var3 = new NetworkJoinRequest();
      var3.a(this.a);
      var3.a(var1.getUUID());
      var3.b(this.h.getId());
      var3.a(var2);
      if (var2 == SessionRequestType.PLAY || var2 == SessionRequestType.PLAY_STARTED) {
         Party var4 = var1.getParty();
         if (var4 != null && var4.getLeader().equals(var1.getUUID()) && !var4.getMembers().isEmpty()) {
            var3.a(new ArrayList(var4.getMembers()));
         }
      }

      return var3;
   }

   private void b(User var1, SessionRequestType var2) {
      NetworkJoinRequest var3 = this.a(var1, var2);
      var1.toPlayer().sendMessage(this.h.F().l().a(this));
      this.g.e().a(() -> {
         this.g.d().writeUTF("reservation-request");
         byte[] var2x = Compression.a(this.g.e().c(), var3);
         this.g.d().writeInt(var2x.length);
         this.g.d().write(var2x);
         this.g.d().flush();
         return null;
      });
   }
}
