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
   private static final int[] c = new int[]{1, 2, 3, 4, 5, 6, 7, 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25};

   public SpectatorMenu(AbstractGame game2) {
      this.game = game2;
   }

   public void a(DefaultUser defaultUser) {
      if (!this.list.isEmpty()) {
         defaultUser.a(this.list.get(0));
      }
   }

   public void a() {
      this.list.clear();
   }

   private Queue<BaseGamer> c() {
      ArrayDeque arrayDeque = new ArrayDeque();

      for (BaseGamer baseGamer : this.game.getGamers()) {
         if (!baseGamer.g()) {
            arrayDeque.add(baseGamer);
         }
      }

      return arrayDeque;
   }

   private void a(int index, InventoryMenu inventoryMenu, InventoryMenu inventoryMenu2) {
      Context context = Contexts.a((VariableProvider) text -> text.equals("page") ? String.valueOf(index - 1) : null);
      inventoryMenu.a(9, defaultUser -> defaultUser.a(inventoryMenu2), new ItemBuilder(Material.ARROW).setDisplayName(this.game.getMessages().getSpectatorTeleporterChangePageName().a(context)).build());
      Context context2 = Contexts.a((VariableProvider) text2 -> text2.equals("page") ? String.valueOf(index) : null);
      inventoryMenu2.a(17, defaultUser2 -> defaultUser2.a(inventoryMenu), new ItemBuilder(Material.ARROW).setDisplayName(this.game.getMessages().getSpectatorTeleporterChangePageName().a(context2)).build());
   }

   private void a(InventoryMenu inventoryMenu, HumanEntity humanEntity) {
      BaseGamer baseGamer = (BaseGamer)this.game.getGamers().a(humanEntity.getUniqueId());
      if (baseGamer == null) {
         humanEntity.closeInventory();
      } else {
         baseGamer.toUser().a(inventoryMenu);
      }
   }

   private void a(int index) {
      if (index == 1) {
         this.list.add(new InventoryMenu(this.game.getMessages().getSpectatorTeleporterName(), 27));
      }

      for (int index2 = this.list.size(); index2 < index; index2++) {
         int index3 = index2 + 1;
         Context context = Contexts.a((VariableProvider) text -> text.equals("page") ? String.valueOf(index3) : null);
         InventoryMenu inventoryMenu = new InventoryMenu(this.game.getMessages().getSpectatorTeleporterPageName().a(context), 27);
         if (!this.list.isEmpty()) {
            this.a(index3, inventoryMenu, this.list.get(this.list.size() - 1));
         }

         this.list.add(inventoryMenu);
      }
   }

   private void b(int index) {
      ArrayList<HumanEntity> list2 = new ArrayList<>();

      while (this.list.size() > index) {
         list2.addAll(this.list.remove(this.list.size() - 1).a().getViewers());
      }

      InventoryMenu inventoryMenu = this.list.get(index - 1);
      if (index == 1) {
         inventoryMenu.a(this.game.getMessages().getSpectatorTeleporterName());
      }

      inventoryMenu.a(17, null, null);

      for (HumanEntity humanEntity : list2) {
         this.a(inventoryMenu, humanEntity);
      }
   }

   private void c(int index) {
      if (index != this.list.size()) {
         if (index > this.list.size()) {
            this.a(index);
         } else {
            this.b(index);
         }
      }
   }

   public void b() {
      Queue queue = this.c();
      int index = queue.size() > 27 ? IntMath.divide(queue.size(), 21, RoundingMode.CEILING) : 1;
      this.c(index);

      for (InventoryMenu inventoryMenu : this.list) {
         for (int index2 = 0; index2 < (index == 1 ? 27 : 21); index2++) {
            int index3 = index == 1 ? index2 : c[index2];
            if (!queue.isEmpty()) {
               this.a(inventoryMenu, index3, (BaseGamer)queue.remove());
            } else {
               inventoryMenu.a(index3, null, null);
            }
         }
      }
   }

   private void a(InventoryMenu inventoryMenu, int index, BaseGamer baseGamer) {
      ItemBuilder itemBuilder = new ItemBuilder(ArcadeMaterial.PLAYER_HEAD);
      itemBuilder.setDisplayName(this.game.getMessages().getSpectatorTargetName().a(baseGamer));
      itemBuilder.setLore(TextRenderer.a(this.game.getMessages().getSpectatorTargetLore(), baseGamer));
      itemBuilder.setPlayerSkullOwner(this.game.getEngine().getPlatform(), baseGamer.toPlayer());
      inventoryMenu.a(index, defaultUser -> {
         Player player = defaultUser.toPlayer();
         player.closeInventory();
         BaseGamer baseGamer2 = (BaseGamer)this.game.getGamers().c(player);
         if (baseGamer2 != null) {
            baseGamer2.getSpectatorOptions().setPlayer(baseGamer.toPlayer());
            if (!baseGamer.f()) {
               if (baseGamer2.getSpectatorOptions().c()) {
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
