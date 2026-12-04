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

   public VoxyParty getParty(UUID var1) {
      PlayerData var2 = VoxyAPI.getAPI().getDataManager().getOrNull(var1);
      if (var2 == null) {
         return null;
      }

      Party var3 = var2.getParty();
      return var3 == null ? null : new VoxyParty(var3);
   }
}
