package ro.fr33styler.arcade.engine.ui.menu;

import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.List;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class InventoryMenu {
   private Inventory a;
   private final Consumer<DefaultUser>[] b;

   public InventoryMenu(String var1, int var2) {
      this.b = new Consumer[var2];
      this.a = Bukkit.createInventory(null, var2, var1);
   }

   public Inventory a() {
      return this.a;
   }

   public void a(String var1) {
      Inventory var2 = this.a;
      this.a = Bukkit.createInventory(null, var2.getSize(), var1);
      this.a.setContents(var2.getContents());

      for (HumanEntity var4 : List.copyOf(var2.getViewers())) {
         var4.openInventory(this.a);
      }
   }

   public boolean a(int var1) {
      return this.b[var1] != null;
   }

   public void a(DefaultUser var1, int var2) {
      Consumer var3 = this.b[var2];
      if (var3 != null) {
         var3.accept(var1);
      }
   }

   public void a(int var1, Consumer<DefaultUser> var2, ItemStack var3) {
      this.b[var1] = var2;
      this.a.setItem(var1, var3);
   }
}
