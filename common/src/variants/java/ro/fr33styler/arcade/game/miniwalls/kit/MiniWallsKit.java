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

   default ItemStack a(MiniWallsMessages var1, MiniWallsKit var2) {
      ItemBuilder var3 = this.b(var1);
      if (this == var2) {
         var3.a(Enchantment.ARROW_INFINITE, 1).a(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
      }

      return var3.a();
   }
}
