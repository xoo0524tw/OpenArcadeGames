package ro.fr33styler.arcade.engine.item;

import ro.fr33styler.arcade.engine.text.Text;

import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import ro.fr33styler.arcade.api.engine.text.Context;

public class ItemBuilder {
   private Material a;
   private int b = 1;
   private final ItemMeta c;

   public ItemBuilder(Material var1) {
      this.a = var1;
      this.c = Bukkit.getItemFactory().getItemMeta(var1);
   }

   public ItemBuilder a(String var1) {
      this.c.setDisplayName(var1);
      return this;
   }

   public ItemBuilder a(Text var1, Context var2) {
      this.c.setDisplayName(var1.a(var2));
      return this;
   }

   public ItemBuilder a(List<String> var1) {
      this.c.setLore(var1);
      return this;
   }

   public ItemBuilder a(ItemFlag... var1) {
      this.c.addItemFlags(var1);
      return this;
   }

   public ItemBuilder a(Enchantment var1, int var2) {
      this.c.addEnchant(var1, var2, true);
      return this;
   }

   public ItemBuilder a(boolean var1) {
      this.c.setUnbreakable(var1);
      return this;
   }

   public ItemBuilder a(Integer var1) {
      this.c.setCustomModelData(var1);
      return this;
   }

   public ItemBuilder a(PlayerProfile var1) {
      if (this.c instanceof SkullMeta var2 && !var1.getTextures().isEmpty()) {
         var2.setOwnerProfile(var1);
      }

      return this;
   }

   public ItemBuilder a(Color var1) {
      if (this.c instanceof LeatherArmorMeta var2) {
         var2.setColor(var1);
      }

      return this;
   }

   public ItemStack a() {
      ItemStack var1 = new ItemStack(this.a, this.b);
      var1.setItemMeta(this.c);
      return var1;
   }
}
