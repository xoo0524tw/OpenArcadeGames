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
   private int a;
   private final UUID b;
   private final Set<UUID> set = new HashSet<>();
   private final Map<UUID, String> map = new HashMap<>();
   private final List<PartyInvitation> list = new ArrayList<>();

   public InternalParty(UUID uuid, int index) {
      this.b = uuid;
      this.a = index;
   }

   public int a() {
      return this.a;
   }

   public void a(int index) {
      this.a = index;
   }

   public UUID getLeader() {
      return this.b;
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

   void e() {
      this.list.removeIf(partyInvitation -> {
         if (partyInvitation.b() > 0) {
            partyInvitation.a(partyInvitation.b() - 1);
            return false;
         } else {
            return true;
         }
      });
   }
}
