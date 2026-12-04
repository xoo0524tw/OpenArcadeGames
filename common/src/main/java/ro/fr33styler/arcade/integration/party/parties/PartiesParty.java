package ro.fr33styler.arcade.integration.party.parties;

import java.util.Collection;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class PartiesParty implements Party {
   private final com.alessiodp.parties.api.interfaces.Party a;

   public PartiesParty(com.alessiodp.parties.api.interfaces.Party var1) {
      this.a = var1;
   }

   public UUID getLeader() {
      return this.a.getLeader();
   }

   public Collection<UUID> getMembers() {
      return this.a.getMembers();
   }
}
