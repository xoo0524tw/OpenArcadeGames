package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import ro.fr33styler.arcade.engine.session.BaseSessions;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class ManagerSnapshot {
   private final Map<String, Session> a = new HashMap<>();
   private final Map<UUID, String> b = new HashMap<>();

   public Map<String, Session> a() {
      return this.a;
   }

   public Map<UUID, String> b() {
      return this.b;
   }

   public void a(BaseSessions<?, ?> baseSessions) {
      this.a.putAll(baseSessions.f());
      this.b.putAll(baseSessions.e());
   }
}
