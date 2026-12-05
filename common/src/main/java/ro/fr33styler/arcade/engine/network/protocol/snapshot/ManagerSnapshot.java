package ro.fr33styler.arcade.engine.network.protocol.snapshot;

import ro.fr33styler.arcade.engine.session.BaseSessions;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class ManagerSnapshot {
   private final Map<String, Session> sessions = new HashMap<>();
   private final Map<UUID, String> rejoins = new HashMap<>();

   public Map<String, Session> getSessions() {
      return this.sessions;
   }

   public Map<UUID, String> getRejoins() {
      return this.rejoins;
   }

   public void captureFrom(BaseSessions<?, ?> baseSessions) {
      this.sessions.putAll(baseSessions.getSessions());
      this.rejoins.putAll(baseSessions.getRejoinGames());
   }
}
