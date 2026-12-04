package ro.fr33styler.arcade.engine.ui.hotbar;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class PlayerHotbar {
   private final Player a;
   private final Runnable[] b = new Runnable[9];

   public PlayerHotbar(Player var1) {
      this.a = var1;
   }

   public boolean a(int var1) {
      return var1 < 9 && this.b[var1] != null;
   }

   public void b(int var1) {
      Runnable var2 = this.b[var1];
      if (var2 != null) {
         var2.run();
      }
   }

   public void a(int var1, Runnable var2, ItemStack var3) {
      this.b[var1] = var2;
      this.a.getInventory().setItem(var1, var3);
   }

   public void a() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.b[var1] != null) {
            this.b[var1] = null;
            this.a.getInventory().setItem(var1, null);
         }
      }
   }
}
