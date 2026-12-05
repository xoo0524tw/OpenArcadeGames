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
   private final Status status;
   private final Result result;
   private final Result result5;
   private final Result result2;
   private final Result result3;
   private ServerConnection serverConnection;
   private AbstractGameManager manager;

   public RemoteSession(String text, Result result4, Result result52, Result result22, Result result32, RemoteSessionStatus status2) {
      this.a = text;
      this.result = result4;
      this.result5 = result52;
      this.result2 = result22;
      this.result3 = result32;
      this.status = status2;
   }

   public void a(ServerConnection serverConnection2, AbstractGameManager manager2) {
      this.serverConnection = serverConnection2;
      this.manager = manager2;
   }

   public String getId() {
      return this.a;
   }

   public Status getStatus() {
      return this.status;
   }

   public Result canPlay(UUID uuid, Collection<UUID> collection) {
      return this.status.players() + collection.size() + 1 > this.status.maximumPlayers() ? new Result(false, this.manager.getMessages().getJoinIsFull()) : this.result;
   }

   public Result canPlay(User user) {
      if (user.getGamer() instanceof BaseGamer var2 && !var2.g()) {
         return new Result(false, var2.getGame().getMessages().getJoinAlreadyInGame());
      } else {
         Party party = user.getParty();
         if (party != null) {
            return !party.getLeader().equals(user.getUUID()) ? new Result(false, this.manager.getEngine().getMessages().getPartyOnlyLeader()) : this.canPlay(user.getUUID(), party.getMembers());
         } else {
            return this.canPlay(user.getUUID(), List.of());
         }
      }
   }

   public void addPlayer(User user) {
      this.b(user, SessionRequestType.PLAY);
   }

   public Result canPlayStarted(UUID uuid, Collection<UUID> collection) {
      return this.status.players() + collection.size() + 1 > this.status.maximumPlayers() ? new Result(false, this.manager.getMessages().getJoinIsFull()) : this.result5;
   }

   public Result canPlayStarted(User user) {
      if (user.getGamer() instanceof BaseGamer var2 && !var2.g()) {
         return new Result(false, var2.getGame().getMessages().getJoinAlreadyInGame());
      } else {
         Party party = user.getParty();
         if (party != null) {
            return !party.getLeader().equals(user.getUUID()) ? new Result(false, this.manager.getEngine().getMessages().getPartyOnlyLeader()) : this.canPlay(user.getUUID(), party.getMembers());
         } else {
            return this.canPlay(user.getUUID(), List.of());
         }
      }
   }

   public void addPlayerStarted(User user) {
      this.b(user, SessionRequestType.PLAY_STARTED);
   }

   public Result canSpectate(UUID uuid) {
      return this.result2;
   }

   public Result canSpectate(User user) {
      if (user.getGamer() instanceof BaseGamer var2) {
         AbstractGame abstractGame = var2.getGame();
         if (abstractGame.getPhase() != abstractGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, abstractGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   public void addSpectator(User user) {
      this.b(user, SessionRequestType.SPECTATE);
   }

   public Result canRejoin(UUID uuid) {
      return this.result3;
   }

   public Result canRejoin(User user) {
      if (user.getGamer() instanceof BaseGamer var2) {
         AbstractGame abstractGame = var2.getGame();
         if (abstractGame.getPhase() != abstractGame.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, abstractGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canRejoin(user.getUUID());
   }

   public void addRejoin(User user) {
      this.b(user, SessionRequestType.REJOIN);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "id" -> this.a;
         case "server_name" -> this.serverConnection.a();
         case "display_name" -> this.manager.getMessages().getDisplayName();
         default -> this.status.getVariable(text);
      };
   }

   private NetworkJoinRequest a(User user, SessionRequestType sessionRequestType) {
      NetworkJoinRequest networkJoinRequest = new NetworkJoinRequest();
      networkJoinRequest.a(this.a);
      networkJoinRequest.a(user.getUUID());
      networkJoinRequest.b(this.manager.getId());
      networkJoinRequest.setSessionRequestType(sessionRequestType);
      if (sessionRequestType == SessionRequestType.PLAY || sessionRequestType == SessionRequestType.PLAY_STARTED) {
         Party party = user.getParty();
         if (party != null && party.getLeader().equals(user.getUUID()) && !party.getMembers().isEmpty()) {
            networkJoinRequest.setList(new ArrayList(party.getMembers()));
         }
      }

      return networkJoinRequest;
   }

   private void b(User user, SessionRequestType sessionRequestType) {
      NetworkJoinRequest networkJoinRequest = this.a(user, sessionRequestType);
      user.toPlayer().sendMessage(this.manager.getMessages().getAutoJoinSendToServer().a(this));
      this.serverConnection.getRemoteJoinController().a(() -> {
         this.serverConnection.d().writeUTF("reservation-request");
         byte[] byteVals = Compression.a(this.serverConnection.getRemoteJoinController().getGson(), networkJoinRequest);
         this.serverConnection.d().writeInt(byteVals.length);
         this.serverConnection.d().write(byteVals);
         this.serverConnection.d().flush();
         return null;
      });
   }
}
