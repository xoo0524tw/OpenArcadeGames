package ro.fr33styler.arcade.engine.listener;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.engine.sign.CommandSign;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.ui.hotbar.PlayerHotbar;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;

import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.api.engine.event.packet.AsyncPacketEntityInteractEvent;
import ro.fr33styler.arcade.api.engine.text.Context;

public class InventoryListener implements Listener {
   private final DefaultEngine engine;

   public InventoryListener(DefaultEngine engine2) {
      this.engine = engine2;
   }

   @EventHandler
   public void a(InventoryClickEvent event) {
      HumanEntity humanEntity = event.getWhoClicked();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(humanEntity.getUniqueId());
      if (defaultUser != null) {
         this.a(defaultUser, event);
         this.b(defaultUser, event);
         this.c(defaultUser, event);
      }
   }

   private void a(DefaultUser defaultUser, InventoryClickEvent event) {
      ArenaSetup arenaSetup = defaultUser.getArenaSetup();
      if (arenaSetup != null && Objects.equals(event.getClickedInventory(), event.getWhoClicked().getInventory()) && arenaSetup.getHotbar().a(event.getSlot())) {
         event.setCancelled(true);
         defaultUser.getArenaSetup().getHotbar().b(event.getSlot());
         defaultUser.toPlayer().closeInventory();
      }
   }

   private void b(DefaultUser defaultUser, InventoryClickEvent event) {
      if (defaultUser.getGamer() instanceof BaseGamer var3 && Objects.equals(event.getClickedInventory(), event.getWhoClicked().getInventory()) && var3.getHotbar().a(event.getSlot())) {
         var3.getHotbar().b(event.getSlot());
         event.setCancelled(true);
      }
   }

   private void c(DefaultUser defaultUser, InventoryClickEvent event) {
      InventoryMenu inventoryMenu = defaultUser.getMenu3();
      if (inventoryMenu != null) {
         if (event.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            event.setCancelled(true);
         } else if (Objects.equals(inventoryMenu.a(), event.getClickedInventory())) {
            event.setCancelled(true);
            inventoryMenu.a(defaultUser, event.getSlot());
         } else {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(InventoryDragEvent event) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(event.getWhoClicked());
      if (defaultUser != null) {
         Player player = defaultUser.toPlayer();
         InventoryMenu inventoryMenu = defaultUser.getMenu3();
         if (inventoryMenu != null) {
            if (event.getRawSlots().size() == 1) {
               int index = (Integer)event.getRawSlots().iterator().next();
               if (Objects.equals(inventoryMenu.a(), this.a(event.getView(), index))) {
                  int index2 = event.getView().convertSlot(index);
                  if (inventoryMenu.a(index2)) {
                     player.setItemOnCursor(event.getOldCursor());
                     inventoryMenu.a(defaultUser, (Integer)event.getInventorySlots().iterator().next());
                     player.setItemOnCursor((org.bukkit.inventory.ItemStack)null);
                  } else {
                     event.setCancelled(true);
                  }
               }
            } else {
               event.setCancelled(true);
            }
         }
      }
   }

   private Inventory a(InventoryView inventoryView, int index) {
      if (index != -999 && index != -1) {
         return index < inventoryView.getTopInventory().getSize() ? inventoryView.getTopInventory() : inventoryView.getBottomInventory();
      } else {
         return null;
      }
   }

   @EventHandler
   public void a(InventoryCloseEvent event) {
      HumanEntity humanEntity = event.getPlayer();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(humanEntity.getUniqueId());
      if (defaultUser != null && defaultUser.getMenu3() != null) {
         defaultUser.d();
      }
   }

   @EventHandler
   public void a(AsyncPacketEntityInteractEvent event) {
      Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
         int index = event.getId();
         Player player = event.getPlayer();
         DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
         if (defaultUser != null && System.currentTimeMillis() - defaultUser.f() >= 250L) {
            defaultUser.a(System.currentTimeMillis());
            defaultUser.b(index);
            defaultUser.a(index);
            this.engine.getDisplayManager().a(index, player);
         }
      });
   }

   @EventHandler(priority = EventPriority.LOW)
   public void a(PlayerJoinEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = this.engine.getUsers().a(player);

      for (LeaderboardGroup leaderboardGroup : this.engine.getDisplayManager().b().values()) {
         defaultUser.a(leaderboardGroup);
      }

      for (LeaderboardToggle leaderboardToggle : this.engine.getDisplayManager().c()) {
         defaultUser.a(leaderboardToggle);
      }

      this.engine.getDatabaseManager().getSqlDatabase().a(player.getUniqueId(), player.getName());

      for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
         for (AbstractGame abstractGame : abstractGameManager.getSessions().d().values()) {
            if (abstractGame.getSettings().isTabPrivate()) {
               PlayerVisibility.b(this.engine.getPlugin(), player, abstractGame.getGamers());
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void a(PlayerQuitEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = this.engine.getUsers().b(player);
      if (defaultUser != null) {
         defaultUser.getViewers().a();
         this.engine.getDisplayManager().getViewers().a(player);
         if (defaultUser.isInGame()) {
            defaultUser.getGamer().leave();
         }
      }
   }

   @EventHandler
   public void a(PlayerChangedWorldEvent event) {
      Player player = event.getPlayer();
      this.engine.getDisplayManager().getViewers().a(player, event.getFrom().getUID());
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         defaultUser.getViewers().a(player, event.getFrom().getUID());
      }
   }

   @EventHandler
   public void a(PlayerDropItemEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         ArenaSetup arenaSetup = defaultUser.getArenaSetup();
         if (arenaSetup != null && arenaSetup.getHotbar().a(player.getInventory().getHeldItemSlot())) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(AsyncPlayerChatEvent event) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(event.getPlayer());
      if (defaultUser != null) {
         this.a(event.getRecipients());
         if (!event.isCancelled() && defaultUser.isInGame() && defaultUser.getGame() instanceof AbstractGame var3 && this.a(var3)) {
            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> this.a(var3, event.getPlayer(), event.getMessage()));
            event.setCancelled(true);
         }

         if (defaultUser.g() && defaultUser.getArenaSetup().getSetupStep() instanceof ChatSetupStep var5) {
            event.setCancelled(true);
            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> var5.a(event.getMessage()));
         }
      }
   }

   private void a(Set<Player> set) {
      set.removeIf(player -> {
         DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
         return defaultUser == null ? false : defaultUser.getGamer() instanceof BaseGamer var3 && var3.getGame().getSettings().isChatPrivate();
      });
   }

   private void a(AbstractGame abstractGame, Player player, String text) {
      Context context = this.a(player.getName(), text);
      String text2 = this.engine.getMessages().getChatWaiting().a(context);
      if (this.engine.hasPlaceholderResolver()) {
         text2 = this.engine.getPlaceholderResolver().a(player, text2);
      }

      abstractGame.getGamers().a(text2);
      Bukkit.getConsoleSender().sendMessage(text2);
   }

   private boolean a(AbstractGame abstractGame) {
      return abstractGame.getPhase() != abstractGame.getPhaseLifecycle().getPlaying() && abstractGame.getSettings().isChatPrivate();
   }

   private Context a(String text, String text2) {
      return Contexts.a((VariableProvider) text3 -> {
         if (text3.equals("player")) {
            return text;
         } else {
            return text3.equals("message") ? text2 : null;
         }
      });
   }

   @EventHandler
   public void a(PlayerAnimationEvent event) {
      if (event.getAnimationType() == PlayerAnimationType.ARM_SWING) {
         Player player = event.getPlayer();
         if (player.getSpectatorTarget() != null) {
            DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
            if (defaultUser != null && defaultUser.getGamer() instanceof BaseGamer var4 && var4.g()) {
               var4.i();
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent event) {
      if (VersionAdapters.get().isMainHandInteract(this.engine.getPlatform(), event)) {
         Player player = event.getPlayer();
         DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
         if (defaultUser != null) {
            if (defaultUser.getGamer() instanceof BaseGamer var4 && player.getSpectatorTarget() == null && EngineUtils.b(event.getAction())) {
               this.a(defaultUser, var4.getHotbar(), player.getInventory().getHeldItemSlot(), event);
            }

            if (defaultUser.g()) {
               ArenaSetup arenaSetup = defaultUser.getArenaSetup();
               ItemStack item = VersionAdapters.get().getMainHandItem(this.engine.getPlatform(), player);
               if (item.getType() == Material.DIAMOND_SWORD && arenaSetup.getSetupStep().d()) {
                  arenaSetup.a(event.getClickedBlock(), player, event.getAction());
               } else if (EngineUtils.b(event.getAction())) {
                  this.a(defaultUser, arenaSetup.getHotbar(), player.getInventory().getHeldItemSlot(), event);
               }
            }

            Block block = event.getClickedBlock();
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK && VersionAdapters.get().isWallSign(block)) {
               CommandSign commandSign = this.engine.getDisplayManager().a(block);
               if (commandSign == null) {
                  return;
               }

               event.setCancelled(true);
               commandSign.a(player);
            }
         }
      }
   }

   private void a(DefaultUser defaultUser, PlayerHotbar playerHotbar, int index, Cancellable cancellable) {
      if (playerHotbar.a(index)) {
         cancellable.setCancelled(true);
         if (System.currentTimeMillis() - defaultUser.f() >= 250L) {
            playerHotbar.b(index);
            defaultUser.a(System.currentTimeMillis());
         }
      }
   }

   @EventHandler
   public void a(PlayerCommandPreprocessEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         String text = event.getMessage().substring(1);
         String text2 = text.split(" ")[0].toLowerCase(Locale.ROOT);
         if (text2.equals("rejoin")) {
            event.setCancelled(true);
            this.engine.getGameManagerRegistry().a(defaultUser);
         } else if (defaultUser.isInGame() && defaultUser.getGame() instanceof AbstractGame var6) {
            boolean flag = player.hasPermission(var6.getManager().getId() + ".admin") || player.hasPermission(var6.getManager().getId() + ".moderator");
            if (text2.equals("leave")) {
               event.setCancelled(true);
               defaultUser.getGamer().leave();
               player.sendMessage(this.engine.getMessages().getGameYouLeft());
            } else if (!flag && !var6.getSettings().getCommandsAllowed().contains(text2)) {
               event.setCancelled(true);
               player.sendMessage(this.engine.getMessages().getRestrictedCommand());
            } else if (text2.equals("start") && flag) {
               event.setCancelled(true);
               var6.handleStartCommand(player);
            }
         }

         if (!event.isCancelled() && defaultUser.g() && defaultUser.getArenaSetup().getSetupStep() instanceof ChatSetupStep var8) {
            event.setCancelled(var8.b(text));
         }
      }
   }
}
