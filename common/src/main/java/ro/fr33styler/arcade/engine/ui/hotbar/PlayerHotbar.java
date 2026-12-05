package ro.fr33styler.arcade.engine.ui.hotbar;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class PlayerHotbar {
   private final Player player;
   private final Runnable[] b = new Runnable[9];

   public PlayerHotbar(Player player2) {
      this.player = player2;
   }

   public boolean a(int index) {
      return index < 9 && this.b[index] != null;
   }

   public void b(int index) {
      Runnable runnable = this.b[index];
      if (runnable != null) {
         runnable.run();
      }
   }

   public void a(int index, Runnable runnable, ItemStack item) {
      this.b[index] = runnable;
      this.player.getInventory().setItem(index, item);
   }

   public void a() {
      for (int index = 0; index < 9; index++) {
         if (this.b[index] != null) {
            this.b[index] = null;
            this.player.getInventory().setItem(index, null);
         }
      }
   }
}
