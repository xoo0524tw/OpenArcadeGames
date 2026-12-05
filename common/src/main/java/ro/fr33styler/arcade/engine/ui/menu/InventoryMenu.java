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

   public InventoryMenu(String text, int index) {
      this.b = new Consumer[index];
      this.a = Bukkit.createInventory(null, index, text);
   }

   public Inventory a() {
      return this.a;
   }

   public void a(String text) {
      Inventory inventory = this.a;
      this.a = Bukkit.createInventory(null, inventory.getSize(), text);
      this.a.setContents(inventory.getContents());

      for (HumanEntity humanEntity : List.copyOf(inventory.getViewers())) {
         humanEntity.openInventory(this.a);
      }
   }

   public boolean a(int index) {
      return this.b[index] != null;
   }

   public void a(DefaultUser defaultUser, int index) {
      Consumer consumer = this.b[index];
      if (consumer != null) {
         consumer.accept(defaultUser);
      }
   }

   public void a(int index, Consumer<DefaultUser> consumer, ItemStack item) {
      this.b[index] = consumer;
      this.a.setItem(index, item);
   }
}
