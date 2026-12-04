package ro.fr33styler.arcade.platform.legacy.input;

import java.util.function.Function;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class V1_12_2SwapHandListener implements SwapHandListener {
   private Function<Player, Boolean> a;

   @EventHandler
   public void a(PlayerSwapHandItemsEvent var1) {
      Boolean var2 = this.a.apply(var1.getPlayer());
      if (var2 != null) {
         var1.setCancelled(var2);
      }
   }

   public void a(Function<Player, Boolean> var1) {
      this.a = var1;
   }
}
