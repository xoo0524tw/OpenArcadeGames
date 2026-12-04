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
   private final Set<UUID> c = new HashSet<>();
   private final Map<UUID, String> d = new HashMap<>();
   private final List<PartyInvitation> e = new ArrayList<>();

   public InternalParty(UUID var1, int var2) {
      this.b = var1;
      this.a = var2;
   }

   public int a() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public UUID getLeader() {
      return this.b;
   }

   public Set<UUID> getMembers() {
      return this.c;
   }

   public Map<UUID, String> c() {
      return this.d;
   }

   public List<PartyInvitation> d() {
      return this.e;
   }

   void e() {
      this.e.removeIf(var0 -> {
         if (var0.b() > 0) {
            var0.a(var0.b() - 1);
            return false;
         } else {
            return true;
         }
      });
   }
}
