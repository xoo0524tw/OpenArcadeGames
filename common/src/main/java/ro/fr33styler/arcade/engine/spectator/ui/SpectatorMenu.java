package ro.fr33styler.arcade.engine.spectator.ui;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;

import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class SpectatorMenu {
   private final AbstractGame game;
   private final List<InventoryMenu> list = new ArrayList<>();
   private static final int[] TARGET_SLOTS = new int[]{1, 2, 3, 4, 5, 6, 7, 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25};

   public SpectatorMenu(AbstractGame game2) {
      this.game = game2;
   }

   public void open(DefaultUser defaultUser) {
      if (!this.list.isEmpty()) {
         defaultUser.openMenu(this.list.get(0));
      }
   }

   public void clear() {
      this.list.clear();
   }

   private Queue<BaseGamer> collectAliveTargets() {
      ArrayDeque arrayDeque = new ArrayDeque();

      for (BaseGamer baseGamer : this.game.getGamers()) {
         if (!baseGamer.isActiveSpectator()) {
            arrayDeque.add(baseGamer);
         }
      }

      return arrayDeque;
   }

   private void linkPages(int index, InventoryMenu inventoryMenu, InventoryMenu inventoryMenu2) {
      Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("page") ? String.valueOf(index - 1) : null);
      inventoryMenu.setSlot(9, defaultUser -> defaultUser.openMenu(inventoryMenu2), new ItemBuilder(Material.ARROW).setDisplayName(this.game.getMessages().getSpectatorTeleporterChangePageName().render(context)).build());
      Context context2 = Contexts.ofVariables((VariableProvider) text2 -> text2.equals("page") ? String.valueOf(index) : null);
      inventoryMenu2.setSlot(17, defaultUser2 -> defaultUser2.openMenu(inventoryMenu), new ItemBuilder(Material.ARROW).setDisplayName(this.game.getMessages().getSpectatorTeleporterChangePageName().render(context2)).build());
   }

   private void reopenMenu(InventoryMenu inventoryMenu, HumanEntity humanEntity) {
      BaseGamer baseGamer = (BaseGamer)this.game.getGamers().a(humanEntity.getUniqueId());
      if (baseGamer == null) {
         humanEntity.closeInventory();
      } else {
         baseGamer.toUser().openMenu(inventoryMenu);
      }
   }

   private void expandPages(int index) {
      if (index == 1) {
         this.list.add(new InventoryMenu(this.game.getMessages().getSpectatorTeleporterName(), 27));
      }

      for (int index2 = this.list.size(); index2 < index; index2++) {
         int index3 = index2 + 1;
         Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("page") ? String.valueOf(index3) : null);
         InventoryMenu inventoryMenu = new InventoryMenu(this.game.getMessages().getSpectatorTeleporterPageName().render(context), 27);
         if (!this.list.isEmpty()) {
            this.linkPages(index3, inventoryMenu, this.list.get(this.list.size() - 1));
         }

         this.list.add(inventoryMenu);
      }
   }

   private void shrinkPages(int index) {
      ArrayList<HumanEntity> list2 = new ArrayList<>();

      while (this.list.size() > index) {
         list2.addAll(this.list.remove(this.list.size() - 1).getInventory().getViewers());
      }

      InventoryMenu inventoryMenu = this.list.get(index - 1);
      if (index == 1) {
         inventoryMenu.setTitle(this.game.getMessages().getSpectatorTeleporterName());
      }

      inventoryMenu.setSlot(17, null, null);

      for (HumanEntity humanEntity : list2) {
         this.reopenMenu(inventoryMenu, humanEntity);
      }
   }

   private void resizePages(int index) {
      if (index != this.list.size()) {
         if (index > this.list.size()) {
            this.expandPages(index);
         } else {
            this.shrinkPages(index);
         }
      }
   }

   public void update() {
      Queue queue = this.collectAliveTargets();
      int index = queue.size() > 27 ? IntMath.divide(queue.size(), 21, RoundingMode.CEILING) : 1;
      this.resizePages(index);

      for (InventoryMenu inventoryMenu : this.list) {
         for (int index2 = 0; index2 < (index == 1 ? 27 : 21); index2++) {
            int index3 = index == 1 ? index2 : TARGET_SLOTS[index2];
            if (!queue.isEmpty()) {
               this.setTargetButton(inventoryMenu, index3, (BaseGamer)queue.remove());
            } else {
               inventoryMenu.setSlot(index3, null, null);
            }
         }
      }
   }

   private void setTargetButton(InventoryMenu inventoryMenu, int index, BaseGamer baseGamer) {
      ItemBuilder itemBuilder = new ItemBuilder(ArcadeMaterial.PLAYER_HEAD);
      itemBuilder.setDisplayName(this.game.getMessages().getSpectatorTargetName().render(baseGamer));
      itemBuilder.setLore(TextRenderer.render(this.game.getMessages().getSpectatorTargetLore(), baseGamer));
      itemBuilder.setPlayerSkullOwner(this.game.getEngine().getPlatform(), baseGamer.toPlayer());
      inventoryMenu.setSlot(index, defaultUser -> {
         Player player = defaultUser.toPlayer();
         player.closeInventory();
         BaseGamer baseGamer2 = (BaseGamer)this.game.getGamers().c(player);
         if (baseGamer2 != null) {
            baseGamer2.getSpectatorOptions().setPlayer(baseGamer.toPlayer());
            if (!baseGamer.isSpectator()) {
               if (baseGamer2.getSpectatorOptions().isFirstPersonMode()) {
                  Player player2 = baseGamer.toPlayer();
                  player.teleport(player2.getLocation());
                  Bukkit.getScheduler().runTask(this.game.getEngine().getPlugin(), () -> {
                     player.setGameMode(GameMode.SPECTATOR);
                     player.setSpectatorTarget(player2);
                     defaultUser.sendTitle(this.game.getMessages().getSpectatorSpectateTitle(), this.game.getMessages().getSpectatorSpectateSubtitle(), baseGamer, 0, 50, 0);
                  });
               } else {
                  player.teleport(baseGamer.toPlayer());
               }
            }
         }
      }, itemBuilder.build());
   }
}
