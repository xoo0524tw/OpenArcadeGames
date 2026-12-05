package ro.fr33styler.arcade.integration.party.pafspigot;

import de.simonsator.partyandfriends.spigot.api.pafplayers.PAFPlayer;
import de.simonsator.partyandfriends.spigot.api.party.PlayerParty;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class PafSpigotParty implements Party {
   private final PlayerParty handle;

   public PafSpigotParty(PlayerParty playerParty) {
      this.handle = playerParty;
   }

   public UUID getLeader() {
      return this.handle.getLeader().getUniqueId();
   }

   public Collection<UUID> getMembers() {
      HashSet set = new HashSet();

      for (PAFPlayer pAFPlayer : this.handle.getPlayers()) {
         set.add(pAFPlayer.getUniqueId());
      }

      return set;
   }
}
