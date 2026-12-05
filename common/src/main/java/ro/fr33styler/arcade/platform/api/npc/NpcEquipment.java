package ro.fr33styler.arcade.platform.api.npc;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public final class NpcEquipment implements Configuration {
   @Setting("main-hand")
   private Material mainHand = Material.AIR;
   @Setting("main-hand-model-data")
   private int mainHandModelData = 0;
   @Setting("off-hand")
   private Material offHand = Material.AIR;
   @Setting("off-hand-model-data")
   private int offHandModelData = 0;
   @Setting("helmet")
   private Material helmet = Material.AIR;
   @Setting("helmet-model-data")
   private int helmetModelData = 0;
   @Setting("chestplate")
   private Material chestplate = Material.AIR;
   @Setting("chestplate-model-data")
   private int chestplateModelData = 0;
   @Setting("leggings")
   private Material leggings = Material.AIR;
   @Setting("leggings-model-data")
   private int leggingsModelData = 0;
   @Setting("boots")
   private Material boots = Material.AIR;
   @Setting("boots-model-data")
   private int bootsModelData = 0;

   public ItemStack getMainHandItem() {
      return this.buildItem(this.mainHand, this.mainHandModelData);
   }

   public ItemStack getOffHandItem() {
      return this.buildItem(this.offHand, this.offHandModelData);
   }

   public ItemStack getHelmetItem() {
      return this.buildItem(this.helmet, this.helmetModelData);
   }

   public ItemStack getChestplateItem() {
      return this.buildItem(this.chestplate, this.chestplateModelData);
   }

   public ItemStack getLeggingsItem() {
      return this.buildItem(this.leggings, this.leggingsModelData);
   }

   public ItemStack getBootsItem() {
      return this.buildItem(this.boots, this.bootsModelData);
   }

   private ItemStack buildItem(Material material, int modelData) {
      ItemMeta itemMeta = Bukkit.getItemFactory().getItemMeta(material);
      if (itemMeta != null) {
         VersionAdapters.applyCustomModelData(itemMeta, modelData == 0 ? null : modelData);
      }

      ItemStack item = new ItemStack(material);
      item.setItemMeta(itemMeta);
      return item;
   }
}
