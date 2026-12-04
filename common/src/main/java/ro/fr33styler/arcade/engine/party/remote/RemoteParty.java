package ro.fr33styler.arcade.engine.party.remote;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class RemoteParty implements Party {
   private final UUID a;
   private final Set<UUID> b;

   public RemoteParty(UUID var1, List<UUID> var2) {
      this.a = var1;
      this.b = new HashSet<>(var2);
   }

   public UUID getLeader() {
      return this.a;
   }

   public Set<UUID> getMembers() {
      return this.b;
   }
}
