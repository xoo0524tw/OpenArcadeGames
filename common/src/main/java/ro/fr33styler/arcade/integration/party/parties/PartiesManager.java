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

   public PartiesParty getParty(UUID var1) {
      PartyPlayer var2 = Parties.getApi().getPartyPlayer(var1);
      if (var2 != null && var2.getPartyId() != null) {
         Party var3 = Parties.getApi().getParty(var2.getPartyId());
         if (var3 != null) {
            return new PartiesParty(var3);
         }
      }

      return null;
   }
}
