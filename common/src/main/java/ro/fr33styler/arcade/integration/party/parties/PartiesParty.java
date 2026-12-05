package ro.fr33styler.arcade.integration.party.parties;

import java.util.Collection;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class PartiesParty implements Party {
   private final com.alessiodp.parties.api.interfaces.Party party;

   public PartiesParty(com.alessiodp.parties.api.interfaces.Party party2) {
      this.party = party2;
   }

   public UUID getLeader() {
      return this.party.getLeader();
   }

   public Collection<UUID> getMembers() {
      return this.party.getMembers();
   }
}
