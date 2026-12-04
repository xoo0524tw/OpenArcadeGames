package ro.fr33styler.arcade.integration.party.pafspigot;

import de.simonsator.partyandfriends.spigot.api.pafplayers.PAFPlayer;
import de.simonsator.partyandfriends.spigot.api.pafplayers.PAFPlayerManager;
import de.simonsator.partyandfriends.spigot.api.party.PlayerParty;
import java.util.UUID;
import org.bukkit.Bukkit;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.party.PartyManager;

public class PafSpigotPartyManager implements PartyManager {
   public void load() {
   }

   public void unload() {
   }

   public boolean hasDependency() {
      return Bukkit.getPluginManager().isPluginEnabled("Spigot-Party-API-PAF");
   }

   public Party getParty(UUID var1) {
      PAFPlayer var2 = PAFPlayerManager.getInstance().getPlayer(var1);
      PlayerParty var3 = de.simonsator.partyandfriends.spigot.api.party.PartyManager.getInstance().getParty(var2);
      return var3 == null ? null : new PafSpigotParty(var3);
   }
}
