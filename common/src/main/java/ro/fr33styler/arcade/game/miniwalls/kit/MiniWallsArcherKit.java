package ro.fr33styler.arcade.game.miniwalls.kit;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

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

   public String a(MiniWallsMessages miniWallsMessages) {
      return miniWallsMessages.getKitArcher();
   }

   public ItemBuilder b(MiniWallsMessages miniWallsMessages) {
      Context context = Contexts.a((VariableProvider) text -> text.equals("kit") ? this.a(miniWallsMessages) : null);
      return new ItemBuilder(Material.BOW).setDisplayName(miniWallsMessages.getGuiKitFormat().a(context)).setLore(miniWallsMessages.getKitArcherLore()).setUnbreakable(true).addFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
   }

   public void a(MiniWallsGamer miniWallsGamer, boolean flag) {
      Player player = miniWallsGamer.toPlayer();
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(ArcadeMaterial.WOODEN_SWORD).setUnbreakable(true).build()});
      player.getInventory()
         .addItem(new ItemStack[]{new ItemBuilder(Material.BOW).addEnchant(VersionAdapters.get().getPowerEnchantment(), 1).addFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS}).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.STONE_PICKAXE).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(ArcadeMaterial.WOODEN_AXE).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(ArcadeMaterial.WOODEN_SHOVEL).setUnbreakable(true).build()});
      if (flag) {
         player.getInventory().addItem(new ItemStack[]{miniWallsGamer.getTeamContext().getTeamSettings().getColor().createWoolItemStack(10)});
      }

      player.getInventory().setItem(8, new ItemStack(Material.ARROW, 4));
   }
}
