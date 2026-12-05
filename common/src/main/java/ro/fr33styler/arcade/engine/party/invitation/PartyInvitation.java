package ro.fr33styler.arcade.engine.party.invitation;

import java.util.UUID;

public class PartyInvitation {
   private final UUID a;
   private int b = 60;

   public PartyInvitation(UUID uuid) {
      this.a = uuid;
   }

   public UUID a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public void a(int index) {
      this.b = index;
   }
}
