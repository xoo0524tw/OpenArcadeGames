package ro.fr33styler.arcade.engine.network.protocol.request;

import ro.fr33styler.arcade.engine.session.request.SessionRequestType;

import java.util.List;
import java.util.UUID;

public class NetworkJoinRequest {
   private String a;
   private UUID b;
   private SessionRequestType c;
   private String d;
   private List<UUID> e;

   public String a() {
      return this.a;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public UUID b() {
      return this.b;
   }

   public void a(UUID var1) {
      this.b = var1;
   }

   public SessionRequestType c() {
      return this.c;
   }

   public void a(SessionRequestType var1) {
      this.c = var1;
   }

   public String d() {
      return this.d;
   }

   public void b(String var1) {
      this.d = var1;
   }

   public List<UUID> e() {
      return this.e == null ? List.of() : this.e;
   }

   public void a(List<UUID> var1) {
      this.e = var1;
   }
}
