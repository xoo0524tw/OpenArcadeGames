package ro.fr33styler.arcade.integration.party.partyandfriends;

import de.simonsator.partyandfriends.api.party.PlayerParty;
import java.util.UUID;
import org.bukkit.Bukkit;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.party.PartyManager;

public class PartyAndFriendsManager implements PartyManager {
   public void load() {
   }

   public void unload() {
   }

   public boolean hasDependency() {
      return Bukkit.getPluginManager().isPluginEnabled("PartyAndFriends");
   }

   public Party getParty(UUID uuid) {
      PlayerParty playerParty = de.simonsator.partyandfriends.api.party.PartyManager.getInstance().getParty(uuid);
      return playerParty == null ? null : new PartyAndFriendsParty(playerParty);
   }
}
