package ro.fr33styler.arcade.integration.party.voxy;

import dev.iiahmed.voxy.player.party.PartyMember;
import dev.iiahmed.voxy.player.party.PartyRole;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class VoxyParty implements Party {
   private final dev.iiahmed.voxy.player.party.Party a;

   public VoxyParty(dev.iiahmed.voxy.player.party.Party var1) {
      this.a = var1;
   }

   public UUID getLeader() {
      return this.a.getLeaderID();
   }

   public Collection<UUID> getMembers() {
      ArrayList<UUID> var1 = new ArrayList<>();

      for (PartyMember var3 : (Collection<PartyMember>)this.a.getMembers()) {
         if (var3.getRole() != PartyRole.LEADER) {
            var1.add(var3.getUniqueID());
         }
      }

      return var1;
   }
}
