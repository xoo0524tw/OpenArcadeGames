package ro.fr33styler.arcade.engine.party.invitation;

import java.util.UUID;

public class PartyInvitation {
   private final UUID target;
   private int remainingSeconds = 60;

   public PartyInvitation(UUID uuid) {
      this.target = uuid;
   }

   public UUID getTarget() {
      return this.target;
   }

   public int getRemainingSeconds() {
      return this.remainingSeconds;
   }

   public void setRemainingSeconds(int index) {
      this.remainingSeconds = index;
   }
}
