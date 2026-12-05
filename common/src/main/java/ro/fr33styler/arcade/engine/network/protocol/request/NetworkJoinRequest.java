package ro.fr33styler.arcade.engine.network.protocol.request;

import ro.fr33styler.arcade.engine.session.request.SessionRequestType;

import java.util.List;
import java.util.UUID;

public class NetworkJoinRequest {
   private String sessionId;
   private UUID playerId;
   private SessionRequestType sessionRequestType;
   private String managerId;
   private List<UUID> list;

   public String getSessionId() {
      return this.sessionId;
   }

   public void setSessionId(String text) {
      this.sessionId = text;
   }

   public UUID getPlayerId() {
      return this.playerId;
   }

   public void setPlayerId(UUID uuid) {
      this.playerId = uuid;
   }

   public SessionRequestType getSessionRequestType() {
      return this.sessionRequestType;
   }

   public void setSessionRequestType(SessionRequestType sessionRequestType2) {
      this.sessionRequestType = sessionRequestType2;
   }

   public String getManagerId() {
      return this.managerId;
   }

   public void setManagerId(String text) {
      this.managerId = text;
   }

   public List<UUID> getPartyMembers() {
      return this.list == null ? List.of() : this.list;
   }

   public void setList(List<UUID> list2) {
      this.list = list2;
   }
}
