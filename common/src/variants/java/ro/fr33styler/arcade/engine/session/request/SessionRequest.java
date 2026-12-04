package ro.fr33styler.arcade.engine.session.request;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.party.Party;

public class SessionRequest {
   private Party a;
   private int b;
   private final Session c;
   private final SessionRequestType d;
   private final AbstractGameManager e;

   public SessionRequest(AbstractGameManager var1, Session var2, SessionRequestType var3) {
      this.c = var2;
      this.d = var3;
      this.e = var1;
   }

   public Session a() {
      return this.c;
   }

   public SessionRequestType b() {
      return this.d;
   }

   public Party c() {
      return this.a;
   }

   public void a(Party var1) {
      this.a = var1;
   }

   public int d() {
      return this.b;
   }

   public void a(int var1) {
      this.b = var1;
   }
}
