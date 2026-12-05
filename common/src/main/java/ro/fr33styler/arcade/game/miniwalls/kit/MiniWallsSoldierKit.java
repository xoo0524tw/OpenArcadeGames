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

public class MiniWallsSoldierKit implements MiniWallsKit {
   public String getId() {
      return "SOLDIER";
   }

   public int getMaxArrows() {
      return 2;
   }

   public int getKillHealAmount() {
      return 3;
   }

   public int getArrowRegenSeconds() {
      return 8;
   }

   public String getDisplayName(MiniWallsMessages miniWallsMessages) {
      return miniWallsMessages.getKitSoldier();
   }

   public ItemBuilder createMenuItemBuilder(MiniWallsMessages miniWallsMessages) {
      Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("kit") ? this.getDisplayName(miniWallsMessages) : null);
      return new ItemBuilder(Material.STONE_SWORD).setDisplayName(miniWallsMessages.getGuiKitFormat().render(context)).setLore(miniWallsMessages.getKitSoldierLore()).setUnbreakable(true).addFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE});
   }

   public void equip(MiniWallsGamer miniWallsGamer, boolean flag) {
      Player player = miniWallsGamer.toPlayer();
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.STONE_SWORD).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.BOW).addEnchant(VersionAdapters.get().getPowerEnchantment(), 1).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.STONE_PICKAXE).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(ArcadeMaterial.WOODEN_AXE).setUnbreakable(true).build()});
      player.getInventory().addItem(new ItemStack[]{new ItemBuilder(ArcadeMaterial.WOODEN_SHOVEL).setUnbreakable(true).build()});
      if (flag) {
         player.getInventory().addItem(new ItemStack[]{miniWallsGamer.getTeamContext().getTeamSettings().getColor().createWoolItemStack(10)});
      }

      player.getInventory().setItem(8, new ItemStack(Material.ARROW, 2));
   }
}
