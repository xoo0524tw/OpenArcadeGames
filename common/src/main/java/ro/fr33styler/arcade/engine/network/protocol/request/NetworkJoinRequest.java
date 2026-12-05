package ro.fr33styler.arcade.engine.network.protocol.request;

import ro.fr33styler.arcade.engine.session.request.SessionRequestType;

import java.util.List;
import java.util.UUID;

public class NetworkJoinRequest {
   private String a;
   private UUID b;
   private SessionRequestType sessionRequestType;
   private String d;
   private List<UUID> list;

   public String a() {
      return this.a;
   }

   public void a(String text) {
      this.a = text;
   }

   public UUID b() {
      return this.b;
   }

   public void a(UUID uuid) {
      this.b = uuid;
   }

   public SessionRequestType getSessionRequestType() {
      return this.sessionRequestType;
   }

   public void setSessionRequestType(SessionRequestType sessionRequestType2) {
      this.sessionRequestType = sessionRequestType2;
   }

   public String d() {
      return this.d;
   }

   public void b(String text) {
      this.d = text;
   }

   public List<UUID> e() {
      return this.list == null ? List.of() : this.list;
   }

   public void setList(List<UUID> list2) {
      this.list = list2;
   }
}
