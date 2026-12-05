package ro.fr33styler.arcade.engine.item;

import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class ItemBuilder {
   private Material material;
   private final byte data;
   private int amount = 1;
   private short durability;
   private final ItemMeta meta;

   public ItemBuilder(Material material) {
      this(material, 0);
   }

   public ItemBuilder(Material material, int data) {
      this.material = material;
      this.data = (byte)data;
      this.meta = Bukkit.getItemFactory().getItemMeta(material);
   }

   public ItemBuilder(ArcadeMaterial material) {
      this(VersionAdapters.get().resolveMaterial(material), VersionAdapters.get().resolveLegacyData(material));
   }

   public ItemBuilder(ColoredBlockType type, ArcadeColor color) {
      this(VersionAdapters.get().resolveColoredMaterial(type, color), VersionAdapters.get().resolveColoredLegacyData(type, color));
   }

   public ItemBuilder setDisplayName(String text) {
      this.meta.setDisplayName(text);
      return this;
   }

   public ItemBuilder setDisplayName(Text text, Context context) {
      this.meta.setDisplayName(text.render(context));
      return this;
   }

   public ItemBuilder setLore(List<String> list) {
      this.meta.setLore(list);
      return this;
   }

   public ItemBuilder addFlags(ItemFlag... itemFlags) {
      this.meta.addItemFlags(itemFlags);
      return this;
   }

   public ItemBuilder addEnchant(Enchantment enchantment, int level) {
      this.meta.addEnchant(enchantment, level, true);
      return this;
   }

   public ItemBuilder setUnbreakable(boolean flag) {
      VersionAdapters.get().setUnbreakable(this.meta, flag);
      return this;
   }

   public ItemBuilder setCustomModelData(Integer modelData) {
      VersionAdapters.get().applyCustomModelData(this.meta, modelData);
      return this;
   }

   public ItemBuilder setSkullOwner(ServerPlatform serverPlatform, SkinTexture skinTexture) {
      if (this.meta instanceof SkullMeta skullMeta) {
         serverPlatform.applySkullTexture(skullMeta, skinTexture);
      }

      return this;
   }

   public ItemBuilder setPlayerSkullOwner(ServerPlatform serverPlatform, Player player) {
      if (this.meta instanceof SkullMeta skullMeta) {
         VersionAdapters.get().applyPlayerSkullOwner(skullMeta, serverPlatform, player);
      }

      return this;
   }

   public ItemBuilder setArrowSkullTexture(ServerPlatform serverPlatform, boolean rightArrow) {
      if (this.meta instanceof SkullMeta skullMeta) {
         VersionAdapters.get().applyArrowSkullTexture(skullMeta, serverPlatform, rightArrow);
      }

      return this;
   }

   public ItemBuilder setConfiguredSkull(ServerPlatform serverPlatform, String profileName, Object urlOrSkinTexture) {
      if (this.meta instanceof SkullMeta skullMeta) {
         VersionAdapters.get().applyConfiguredSkullTexture(skullMeta, serverPlatform, profileName, urlOrSkinTexture);
      }

      return this;
   }

   public ItemBuilder setLeatherColor(Color color) {
      if (this.meta instanceof LeatherArmorMeta leatherMeta) {
         leatherMeta.setColor(color);
      }

      return this;
   }

   public ItemStack build() {
      ItemStack item = VersionAdapters.get().buildItemStack(this.material, this.amount, this.durability, this.data);
      item.setItemMeta(this.meta);
      return item;
   }
}
