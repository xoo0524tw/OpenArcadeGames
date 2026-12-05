package ro.fr33styler.arcade.integration.party.partyandfriends;

import de.simonsator.partyandfriends.api.pafplayers.OnlinePAFPlayer;
import de.simonsator.partyandfriends.api.party.PlayerParty;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class PartyAndFriendsParty implements Party {
   private final PlayerParty handle;

   public PartyAndFriendsParty(PlayerParty playerParty) {
      this.handle = playerParty;
   }

   public UUID getLeader() {
      return this.handle.getLeader().getUniqueId();
   }

   public Collection<UUID> getMembers() {
      HashSet set = new HashSet();

      for (OnlinePAFPlayer onlinePAFPlayer : this.handle.getPlayers()) {
         set.add(onlinePAFPlayer.getUniqueId());
      }

      return set;
   }
}
