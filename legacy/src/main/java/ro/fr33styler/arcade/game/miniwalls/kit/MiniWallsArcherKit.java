package ro.fr33styler.arcade.game.miniwalls.kit;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsArcherKit implements MiniWallsKit {
   public String a() {
      return "ARCHER";
   }

   public int b() {
      return 4;
   }

   public int d() {
      return 3;
   }

   public int c() {
      return 4;
   }

   public String a(MiniWallsMessages var1) {
      return var1.aH();
   }

   public ItemBuilder b(MiniWallsMessages var1) {
      Context var2 = Contexts.a((VariableProvider)var2x -> var2x.equals("kit") ? this.a(var1) : null);
      return new ItemBuilder(Material.BOW, 0).a(var1.aA().a(var2)).a(var1.bE()).a(true).a(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
   }

   public void a(MiniWallsGamer var1, boolean var2) {
      Player var3 = var1.toPlayer();
      var3.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.WOOD_SWORD, 0).a(true).a()});
      var3.getInventory()
         .addItem(new ItemStack[]{new ItemBuilder(Material.BOW, 0).a(Enchantment.ARROW_DAMAGE, 1).a(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS}).a(true).a()});
      var3.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.STONE_PICKAXE, 0).a(true).a()});
      var3.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.WOOD_AXE, 0).a(true).a()});
      var3.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.WOOD_SPADE, 0).a(true).a()});
      if (var2) {
         var3.getInventory().addItem(new ItemStack[]{new ItemStack(Material.WOOL, 10, (short)0, (byte)var1.x().h().a().a())});
      }

      var3.getInventory().setItem(8, new ItemStack(Material.ARROW, 4));
   }
}
