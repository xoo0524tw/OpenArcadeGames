package ro.fr33styler.arcade.game.miniwalls.kit;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

public interface MiniWallsKit {
   String a();

   int b();

   int c();

   int d();

   String a(MiniWallsMessages var1);

   void a(MiniWallsGamer var1, boolean var2);

   ItemBuilder b(MiniWallsMessages var1);

   default ItemStack a(MiniWallsMessages miniWallsMessages, MiniWallsKit miniWallsKit) {
      ItemBuilder itemBuilder = this.b(miniWallsMessages);
      if (this == miniWallsKit) {
         itemBuilder.addEnchant(Enchantment.ARROW_INFINITE, 1).addFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
      }

      return itemBuilder.build();
   }
}
