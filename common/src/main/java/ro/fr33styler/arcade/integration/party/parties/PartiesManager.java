package ro.fr33styler.arcade.integration.party.parties;

import com.alessiodp.parties.api.Parties;
import com.alessiodp.parties.api.interfaces.Party;
import com.alessiodp.parties.api.interfaces.PartyPlayer;
import java.util.UUID;
import org.bukkit.Bukkit;
import ro.fr33styler.arcade.api.engine.party.PartyManager;

public class PartiesManager implements PartyManager {
   public void load() {
   }

   public void unload() {
   }

   public boolean hasDependency() {
      return Bukkit.getPluginManager().isPluginEnabled("Parties");
   }

   public PartiesParty getParty(UUID uuid) {
      PartyPlayer partyPlayer = Parties.getApi().getPartyPlayer(uuid);
      if (partyPlayer != null && partyPlayer.getPartyId() != null) {
         Party party = Parties.getApi().getParty(partyPlayer.getPartyId());
         if (party != null) {
            return new PartiesParty(party);
         }
      }

      return null;
   }
}
