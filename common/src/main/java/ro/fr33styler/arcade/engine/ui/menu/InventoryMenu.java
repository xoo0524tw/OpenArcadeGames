package ro.fr33styler.arcade.engine.ui.menu;

import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.List;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class InventoryMenu {
   private Inventory inventory;
   private final Consumer<DefaultUser>[] actions;

   public InventoryMenu(String text, int index) {
      this.actions = new Consumer[index];
      this.inventory = Bukkit.createInventory(null, index, text);
   }

   public Inventory getInventory() {
      return this.inventory;
   }

   public void setTitle(String text) {
      Inventory inventory = this.inventory;
      this.inventory = Bukkit.createInventory(null, inventory.getSize(), text);
      this.inventory.setContents(inventory.getContents());

      for (HumanEntity humanEntity : List.copyOf(inventory.getViewers())) {
         humanEntity.openInventory(this.inventory);
      }
   }

   public boolean hasAction(int index) {
      return this.actions[index] != null;
   }

   public void handleClick(DefaultUser defaultUser, int index) {
      Consumer consumer = this.actions[index];
      if (consumer != null) {
         consumer.accept(defaultUser);
      }
   }

   public void setSlot(int index, Consumer<DefaultUser> consumer, ItemStack item) {
      this.actions[index] = consumer;
      this.inventory.setItem(index, item);
   }
}
