package ro.fr33styler.arcade.integration.party.partyandfriends;

import de.simonsator.partyandfriends.api.pafplayers.OnlinePAFPlayer;
import de.simonsator.partyandfriends.api.party.PlayerParty;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.party.Party;

public class PartyAndFriendsParty implements Party {
   private final PlayerParty a;

   public PartyAndFriendsParty(PlayerParty playerParty) {
      this.a = playerParty;
   }

   public UUID getLeader() {
      return this.a.getLeader().getUniqueId();
   }

   public Collection<UUID> getMembers() {
      HashSet set = new HashSet();

      for (OnlinePAFPlayer onlinePAFPlayer : this.a.getPlayers()) {
         set.add(onlinePAFPlayer.getUniqueId());
      }

      return set;
   }
}
