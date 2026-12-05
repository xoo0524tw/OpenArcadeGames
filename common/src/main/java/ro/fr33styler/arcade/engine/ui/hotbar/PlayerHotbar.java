package ro.fr33styler.arcade.engine.ui.hotbar;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class PlayerHotbar {
   private final Player player;
   private final Runnable[] actions = new Runnable[9];

   public PlayerHotbar(Player player2) {
      this.player = player2;
   }

   public boolean hasAction(int index) {
      return index < 9 && this.actions[index] != null;
   }

   public void trigger(int index) {
      Runnable runnable = this.actions[index];
      if (runnable != null) {
         runnable.run();
      }
   }

   public void setSlot(int index, Runnable runnable, ItemStack item) {
      this.actions[index] = runnable;
      this.player.getInventory().setItem(index, item);
   }

   public void clear() {
      for (int index = 0; index < 9; index++) {
         if (this.actions[index] != null) {
            this.actions[index] = null;
            this.player.getInventory().setItem(index, null);
         }
      }
   }
}
