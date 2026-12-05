package ro.fr33styler.arcade.platform.legacy.input;

import java.util.function.Function;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class V1_12_2SwapHandListener implements SwapHandListener {
   private Function<Player, Boolean> handler;

   @EventHandler
   public void onSwapHandItems(PlayerSwapHandItemsEvent event) {
      Boolean cancelled = this.handler.apply(event.getPlayer());
      if (cancelled != null) {
         event.setCancelled(cancelled);
      }
   }

   @Override
   public void setHandler(Function<Player, Boolean> handler) {
      this.handler = handler;
   }
}
