package ro.fr33styler.arcade.integration.party.voxy;

import dev.iiahmed.voxy.player.party.PartyMember;
import dev.iiahmed.voxy.player.party.PartyRole;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class VoxyParty implements Party {
   private final dev.iiahmed.voxy.player.party.Party party;

   public VoxyParty(dev.iiahmed.voxy.player.party.Party party2) {
      this.party = party2;
   }

   public UUID getLeader() {
      return this.party.getLeaderID();
   }

   public Collection<UUID> getMembers() {
      ArrayList<UUID> list = new ArrayList<>();

      for (PartyMember partyMember : (Collection<PartyMember>)this.party.getMembers()) {
         if (partyMember.getRole() != PartyRole.LEADER) {
            list.add(partyMember.getUniqueID());
         }
      }

      return list;
   }
}
