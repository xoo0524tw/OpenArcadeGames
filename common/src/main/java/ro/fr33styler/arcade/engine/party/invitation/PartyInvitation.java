package ro.fr33styler.arcade.engine.party.invitation;

import java.util.UUID;

public class PartyInvitation {
   private final UUID a;
   private int b = 60;

   public PartyInvitation(UUID var1) {
      this.a = var1;
   }

   public UUID a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public void a(int var1) {
      this.b = var1;
   }
}
