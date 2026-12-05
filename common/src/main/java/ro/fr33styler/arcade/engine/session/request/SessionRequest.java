package ro.fr33styler.arcade.engine.session.request;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.party.Party;

public class SessionRequest {
   private Party party;
   private int elapsedSeconds;
   private final Session session;
   private final SessionRequestType sessionRequestType;
   private final AbstractGameManager manager;

   public SessionRequest(AbstractGameManager manager2, Session session2, SessionRequestType sessionRequestType2) {
      this.session = session2;
      this.sessionRequestType = sessionRequestType2;
      this.manager = manager2;
   }

   public Session getSession() {
      return this.session;
   }

   public SessionRequestType getSessionRequestType() {
      return this.sessionRequestType;
   }

   public Party getParty() {
      return this.party;
   }

   public void setParty(Party party2) {
      this.party = party2;
   }

   public int getElapsedSeconds() {
      return this.elapsedSeconds;
   }

   public void setElapsedSeconds(int index) {
      this.elapsedSeconds = index;
   }
}
