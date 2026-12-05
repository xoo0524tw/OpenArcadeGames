package ro.fr33styler.arcade.game.miniwalls.kit;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

public interface MiniWallsKit {
   String getId();

   int getMaxArrows();

   int getArrowRegenSeconds();

   int getKillHealAmount();

   String getDisplayName(MiniWallsMessages var1);

   void equip(MiniWallsGamer var1, boolean var2);

   ItemBuilder createMenuItemBuilder(MiniWallsMessages var1);

   default ItemStack createMenuItem(MiniWallsMessages miniWallsMessages, MiniWallsKit miniWallsKit) {
      ItemBuilder itemBuilder = this.createMenuItemBuilder(miniWallsMessages);
      if (this == miniWallsKit) {
         itemBuilder.addEnchant(Enchantment.ARROW_INFINITE, 1).addFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
      }

      return itemBuilder.build();
   }
}
