package ro.fr33styler.arcade.engine.party.internal;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class InternalPartyListener implements Listener {
   private final InternalPartyManager manager;

   public InternalPartyListener(InternalPartyManager manager2) {
      this.manager = manager2;
   }

   @EventHandler
   public void onPlayerJoin(PlayerJoinEvent event) {
      Player player = event.getPlayer();
      InternalParty internalParty = this.manager.getParty(player.getUniqueId());
      if (internalParty != null && internalParty.getLeader().equals(player.getUniqueId())) {
         internalParty.setOfflinePurgeTimer(this.manager.getSettings().getPurgeOfflinePartiesInSeconds());
      }
   }
}
