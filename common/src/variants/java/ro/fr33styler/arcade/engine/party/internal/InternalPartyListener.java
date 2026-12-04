package ro.fr33styler.arcade.engine.party.internal;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class InternalPartyListener implements Listener {
   private final InternalPartyManager a;

   public InternalPartyListener(InternalPartyManager var1) {
      this.a = var1;
   }

   @EventHandler
   public void a(PlayerJoinEvent var1) {
      Player var2 = var1.getPlayer();
      InternalParty var3 = this.a.getParty(var2.getUniqueId());
      if (var3 != null && var3.getLeader().equals(var2.getUniqueId())) {
         var3.a(this.a.b().c());
      }
   }
}
