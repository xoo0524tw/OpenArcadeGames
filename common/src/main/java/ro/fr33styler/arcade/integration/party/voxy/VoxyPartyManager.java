package ro.fr33styler.arcade.integration.party.voxy;

import dev.iiahmed.voxy.api.VoxyAPI;
import dev.iiahmed.voxy.player.PlayerData;
import dev.iiahmed.voxy.player.party.Party;
import java.util.UUID;
import org.bukkit.Bukkit;
import ro.fr33styler.arcade.api.engine.party.PartyManager;

public class VoxyPartyManager implements PartyManager {
   public void load() {
   }

   public void unload() {
   }

   public boolean hasDependency() {
      return Bukkit.getPluginManager().isPluginEnabled("Voxy");
   }

   public VoxyParty getParty(UUID uuid) {
      PlayerData playerData = VoxyAPI.getAPI().getDataManager().getOrNull(uuid);
      if (playerData == null) {
         return null;
      }

      Party party = playerData.getParty();
      return party == null ? null : new VoxyParty(party);
   }
}
