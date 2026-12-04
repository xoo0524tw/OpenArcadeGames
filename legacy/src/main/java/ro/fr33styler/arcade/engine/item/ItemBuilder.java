package ro.fr33styler.arcade.engine.item;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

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
import ro.fr33styler.arcade.api.engine.text.Context;

public class ItemBuilder {
   private Material a;
   private final byte b;
   private int c = 1;
   private short d;
   private final ItemMeta e;

   public ItemBuilder(Material var1, int var2) {
      this.a = var1;
      this.b = (byte)var2;
      this.e = Bukkit.getItemFactory().getItemMeta(var1);
   }

   public ItemBuilder a(String var1) {
      this.e.setDisplayName(var1);
      return this;
   }

   public ItemBuilder a(Text var1, Context var2) {
      this.e.setDisplayName(var1.a(var2));
      return this;
   }

   public ItemBuilder a(List<String> var1) {
      this.e.setLore(var1);
      return this;
   }

   public ItemBuilder a(ItemFlag... var1) {
      this.e.addItemFlags(var1);
      return this;
   }

   public ItemBuilder a(Enchantment var1, int var2) {
      this.e.addEnchant(var1, var2, true);
      return this;
   }

   public ItemBuilder a(boolean var1) {
      this.e.spigot().setUnbreakable(var1);
      return this;
   }

   public ItemBuilder a(ServerPlatform var1, SkinTexture var2) {
      if (this.e instanceof SkullMeta var3) {
         var1.a(var3, var2);
      }

      return this;
   }

   public ItemBuilder a(Color var1) {
      if (this.e instanceof LeatherArmorMeta var2) {
         var2.setColor(var1);
      }

      return this;
   }

   public ItemStack a() {
      ItemStack var1 = new ItemStack(this.a, this.c, this.d, this.b);
      var1.setItemMeta(this.e);
      if (this.a.getMaxDurability() > 0) {
         var1.setDurability(this.d);
      }

      return var1;
   }
}
