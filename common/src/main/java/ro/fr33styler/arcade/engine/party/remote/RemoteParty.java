package ro.fr33styler.arcade.engine.party.remote;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class RemoteParty implements Party {
   private final UUID leader;
   private final Set<UUID> set;

   public RemoteParty(UUID uuid, List<UUID> list) {
      this.leader = uuid;
      this.set = new HashSet<>(list);
   }

   public UUID getLeader() {
      return this.leader;
   }

   public Set<UUID> getMembers() {
      return this.set;
   }
}
