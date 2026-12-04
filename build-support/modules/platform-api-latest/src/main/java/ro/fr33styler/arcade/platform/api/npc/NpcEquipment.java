package ro.fr33styler.arcade.platform.api.npc;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public final class NpcEquipment implements Configuration {
   @Setting("main-hand")
   private Material a = Material.AIR;
   @Setting("main-hand-model-data")
   private int b = 0;
   @Setting("off-hand")
   private Material c = Material.AIR;
   @Setting("off-hand-model-data")
   private int d = 0;
   @Setting("helmet")
   private Material e = Material.AIR;
   @Setting("helmet-model-data")
   private int f = 0;
   @Setting("chestplate")
   private Material g = Material.AIR;
   @Setting("chestplate-model-data")
   private int h = 0;
   @Setting("leggings")
   private Material i = Material.AIR;
   @Setting("leggings-model-data")
   private int j = 0;
   @Setting("boots")
   private Material k = Material.AIR;
   @Setting("boots-model-data")
   private int l = 0;

   public ItemStack a() {
      return this.a(this.a, this.b);
   }

   public ItemStack b() {
      return this.a(this.c, this.d);
   }

   public ItemStack c() {
      return this.a(this.e, this.f);
   }

   public ItemStack d() {
      return this.a(this.g, this.h);
   }

   public ItemStack e() {
      return this.a(this.i, this.j);
   }

   public ItemStack f() {
      return this.a(this.k, this.l);
   }

   private ItemStack a(Material var1, int var2) {
      ItemMeta var3 = Bukkit.getItemFactory().getItemMeta(var1);
      if (var3 != null) {
         var3.setCustomModelData(var2 == 0 ? null : var2);
      }

      ItemStack var4 = new ItemStack(var1);
      var4.setItemMeta(var3);
      return var4;
   }
}
