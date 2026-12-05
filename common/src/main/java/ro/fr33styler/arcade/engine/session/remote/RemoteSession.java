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
   private final String id;
   private final Status status;
   private final Result result;
   private final Result playStartedResult;
   private final Result spectateResult;
   private final Result rejoinResult;
   private ServerConnection serverConnection;
   private AbstractGameManager manager;

   public RemoteSession(String text, Result result4, Result result52, Result result22, Result result32, RemoteSessionStatus status2) {
      this.id = text;
      this.result = result4;
      this.playStartedResult = result52;
      this.spectateResult = result22;
      this.rejoinResult = result32;
      this.status = status2;
   }

   public void attach(ServerConnection serverConnection2, AbstractGameManager manager2) {
      this.serverConnection = serverConnection2;
      this.manager = manager2;
   }

   public String getId() {
      return this.id;
   }

   public Status getStatus() {
      return this.status;
   }

   public Result canPlay(UUID uuid, Collection<UUID> collection) {
      return this.status.players() + collection.size() + 1 > this.status.maximumPlayers() ? new Result(false, this.manager.getMessages().getJoinIsFull()) : this.result;
   }

   public Result canPlay(User user) {
      if (user.getGamer() instanceof BaseGamer var2 && !var2.isActiveSpectator()) {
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
      this.sendJoinRequest(user, SessionRequestType.PLAY);
   }

   public Result canPlayStarted(UUID uuid, Collection<UUID> collection) {
      return this.status.players() + collection.size() + 1 > this.status.maximumPlayers() ? new Result(false, this.manager.getMessages().getJoinIsFull()) : this.playStartedResult;
   }

   public Result canPlayStarted(User user) {
      if (user.getGamer() instanceof BaseGamer var2 && !var2.isActiveSpectator()) {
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
      this.sendJoinRequest(user, SessionRequestType.PLAY_STARTED);
   }

   public Result canSpectate(UUID uuid) {
      return this.spectateResult;
   }

   public Result canSpectate(User user) {
      if (user.getGamer() instanceof BaseGamer var2) {
         AbstractGame abstractGame = var2.getGame();
         if (abstractGame.getPhase() != abstractGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, abstractGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   public void addSpectator(User user) {
      this.sendJoinRequest(user, SessionRequestType.SPECTATE);
   }

   public Result canRejoin(UUID uuid) {
      return this.rejoinResult;
   }

   public Result canRejoin(User user) {
      if (user.getGamer() instanceof BaseGamer var2) {
         AbstractGame abstractGame = var2.getGame();
         if (abstractGame.getPhase() != abstractGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, abstractGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canRejoin(user.getUUID());
   }

   public void addRejoin(User user) {
      this.sendJoinRequest(user, SessionRequestType.REJOIN);
   }

   public String getVariable(String text) {
      return switch (text) {
         case "id" -> this.id;
         case "server_name" -> this.serverConnection.getServerName();
         case "display_name" -> this.manager.getMessages().getDisplayName();
         default -> this.status.getVariable(text);
      };
   }

   private NetworkJoinRequest createJoinRequest(User user, SessionRequestType sessionRequestType) {
      NetworkJoinRequest networkJoinRequest = new NetworkJoinRequest();
      networkJoinRequest.setSessionId(this.id);
      networkJoinRequest.setPlayerId(user.getUUID());
      networkJoinRequest.setManagerId(this.manager.getId());
      networkJoinRequest.setSessionRequestType(sessionRequestType);
      if (sessionRequestType == SessionRequestType.PLAY || sessionRequestType == SessionRequestType.PLAY_STARTED) {
         Party party = user.getParty();
         if (party != null && party.getLeader().equals(user.getUUID()) && !party.getMembers().isEmpty()) {
            networkJoinRequest.setList(new ArrayList(party.getMembers()));
         }
      }

      return networkJoinRequest;
   }

   private void sendJoinRequest(User user, SessionRequestType sessionRequestType) {
      NetworkJoinRequest networkJoinRequest = this.createJoinRequest(user, sessionRequestType);
      user.toPlayer().sendMessage(this.manager.getMessages().getAutoJoinSendToServer().render(this));
      this.serverConnection.getRemoteJoinController().submitAsync(() -> {
         this.serverConnection.getOutputStream().writeUTF("reservation-request");
         byte[] byteVals = Compression.compressJson(this.serverConnection.getRemoteJoinController().getGson(), networkJoinRequest);
         this.serverConnection.getOutputStream().writeInt(byteVals.length);
         this.serverConnection.getOutputStream().write(byteVals);
         this.serverConnection.getOutputStream().flush();
         return null;
      });
   }
}
