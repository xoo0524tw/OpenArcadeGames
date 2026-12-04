package ro.fr33styler.arcade.integration.party.pafspigot;

import de.simonsator.partyandfriends.spigot.api.pafplayers.PAFPlayer;
import de.simonsator.partyandfriends.spigot.api.party.PlayerParty;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class PafSpigotParty implements Party {
   private final PlayerParty a;

   public PafSpigotParty(PlayerParty var1) {
      this.a = var1;
   }

   public UUID getLeader() {
      return this.a.getLeader().getUniqueId();
   }

   public Collection<UUID> getMembers() {
      HashSet var1 = new HashSet();

      for (PAFPlayer var3 : this.a.getPlayers()) {
         var1.add(var3.getUniqueId());
      }

      return var1;
   }
}
