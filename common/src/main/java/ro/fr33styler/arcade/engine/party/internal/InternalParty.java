package ro.fr33styler.arcade.engine.party.internal;

import ro.fr33styler.arcade.engine.party.invitation.PartyInvitation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class InternalParty implements Party {
   private int offlinePurgeTimer;
   private final UUID leader;
   private final Set<UUID> set = new HashSet<>();
   private final Map<UUID, String> map = new HashMap<>();
   private final List<PartyInvitation> list = new ArrayList<>();

   public InternalParty(UUID uuid, int index) {
      this.leader = uuid;
      this.offlinePurgeTimer = index;
   }

   public int getOfflinePurgeTimer() {
      return this.offlinePurgeTimer;
   }

   public void setOfflinePurgeTimer(int index) {
      this.offlinePurgeTimer = index;
   }

   public UUID getLeader() {
      return this.leader;
   }

   public Set<UUID> getMembers() {
      return this.set;
   }

   public Map<UUID, String> getMap() {
      return this.map;
   }

   public List<PartyInvitation> getList() {
      return this.list;
   }

   void tickInvitations() {
      this.list.removeIf(partyInvitation -> {
         if (partyInvitation.getRemainingSeconds() > 0) {
            partyInvitation.setRemainingSeconds(partyInvitation.getRemainingSeconds() - 1);
            return false;
         } else {
            return true;
         }
      });
   }
}
