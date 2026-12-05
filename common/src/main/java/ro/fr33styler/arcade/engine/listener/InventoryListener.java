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
   public void onInventoryClick(InventoryClickEvent event) {
      HumanEntity humanEntity = event.getWhoClicked();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(humanEntity.getUniqueId());
      if (defaultUser != null) {
         this.handleSetupHotbarClick(defaultUser, event);
         this.handleGamerHotbarClick(defaultUser, event);
         this.handleMenuClick(defaultUser, event);
      }
   }

   private void handleSetupHotbarClick(DefaultUser defaultUser, InventoryClickEvent event) {
      ArenaSetup arenaSetup = defaultUser.getArenaSetup();
      if (arenaSetup != null && Objects.equals(event.getClickedInventory(), event.getWhoClicked().getInventory()) && arenaSetup.getHotbar().hasAction(event.getSlot())) {
         event.setCancelled(true);
         defaultUser.getArenaSetup().getHotbar().trigger(event.getSlot());
         defaultUser.toPlayer().closeInventory();
      }
   }

   private void handleGamerHotbarClick(DefaultUser defaultUser, InventoryClickEvent event) {
      if (defaultUser.getGamer() instanceof BaseGamer var3 && Objects.equals(event.getClickedInventory(), event.getWhoClicked().getInventory()) && var3.getHotbar().hasAction(event.getSlot())) {
         var3.getHotbar().trigger(event.getSlot());
         event.setCancelled(true);
      }
   }

   private void handleMenuClick(DefaultUser defaultUser, InventoryClickEvent event) {
      InventoryMenu inventoryMenu = defaultUser.getOpenMenu();
      if (inventoryMenu != null) {
         if (event.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            event.setCancelled(true);
         } else if (Objects.equals(inventoryMenu.getInventory(), event.getClickedInventory())) {
            event.setCancelled(true);
            inventoryMenu.handleClick(defaultUser, event.getSlot());
         } else {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onInventoryDrag(InventoryDragEvent event) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(event.getWhoClicked());
      if (defaultUser != null) {
         Player player = defaultUser.toPlayer();
         InventoryMenu inventoryMenu = defaultUser.getOpenMenu();
         if (inventoryMenu != null) {
            if (event.getRawSlots().size() == 1) {
               int index = (Integer)event.getRawSlots().iterator().next();
               if (Objects.equals(inventoryMenu.getInventory(), this.getClickedInventory(event.getView(), index))) {
                  int index2 = event.getView().convertSlot(index);
                  if (inventoryMenu.hasAction(index2)) {
                     player.setItemOnCursor(event.getOldCursor());
                     inventoryMenu.handleClick(defaultUser, (Integer)event.getInventorySlots().iterator().next());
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

   private Inventory getClickedInventory(InventoryView inventoryView, int index) {
      if (index != -999 && index != -1) {
         return index < inventoryView.getTopInventory().getSize() ? inventoryView.getTopInventory() : inventoryView.getBottomInventory();
      } else {
         return null;
      }
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent event) {
      HumanEntity humanEntity = event.getPlayer();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(humanEntity.getUniqueId());
      if (defaultUser != null && defaultUser.getOpenMenu() != null) {
         defaultUser.closeMenu();
      }
   }

   @EventHandler
   public void onAsyncPacketEntityInteract(AsyncPacketEntityInteractEvent event) {
      Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
         int index = event.getId();
         Player player = event.getPlayer();
         DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
         if (defaultUser != null && System.currentTimeMillis() - defaultUser.getLastInteractionTime() >= 250L) {
            defaultUser.setLastInteractionTime(System.currentTimeMillis());
            defaultUser.interactLeaderboardToggle(index);
            defaultUser.interactLeaderboard(index);
            this.engine.getDisplayManager().handleNpcInteract(index, player);
         }
      });
   }

   @EventHandler(priority = EventPriority.LOW)
   public void onPlayerJoin(PlayerJoinEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = this.engine.getUsers().addUser(player);

      for (LeaderboardGroup leaderboardGroup : this.engine.getDisplayManager().getLeaderboardGroups().values()) {
         defaultUser.addLeaderboardDisplay(leaderboardGroup);
      }

      for (LeaderboardToggle leaderboardToggle : this.engine.getDisplayManager().getLeaderboardToggles()) {
         defaultUser.addLeaderboardToggle(leaderboardToggle);
      }

      this.engine.getDatabaseManager().getSqlDatabase().upsertPlayer(player.getUniqueId(), player.getName());

      for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
         for (AbstractGame abstractGame : abstractGameManager.getSessions().getGames().values()) {
            if (abstractGame.getSettings().isTabPrivate()) {
               PlayerVisibility.hideFromRegistry(this.engine.getPlugin(), player, abstractGame.getGamers());
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onPlayerQuit(PlayerQuitEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = this.engine.getUsers().removeUser(player);
      if (defaultUser != null) {
         defaultUser.getViewers().clear();
         this.engine.getDisplayManager().getViewers().hideWorld(player);
         if (defaultUser.isInGame()) {
            defaultUser.getGamer().leave();
         }
      }
   }

   @EventHandler
   public void onPlayerChangedWorld(PlayerChangedWorldEvent event) {
      Player player = event.getPlayer();
      this.engine.getDisplayManager().getViewers().hideWorld(player, event.getFrom().getUID());
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         defaultUser.getViewers().hideWorld(player, event.getFrom().getUID());
      }
   }

   @EventHandler
   public void onPlayerDropItem(PlayerDropItemEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         ArenaSetup arenaSetup = defaultUser.getArenaSetup();
         if (arenaSetup != null && arenaSetup.getHotbar().hasAction(player.getInventory().getHeldItemSlot())) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void onAsyncPlayerChat(AsyncPlayerChatEvent event) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(event.getPlayer());
      if (defaultUser != null) {
         this.filterPrivateChatRecipients(event.getRecipients());
         if (!event.isCancelled() && defaultUser.isInGame() && defaultUser.getGame() instanceof AbstractGame var3 && this.isWaitingPrivateChat(var3)) {
            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> this.broadcastWaitingChat(var3, event.getPlayer(), event.getMessage()));
            event.setCancelled(true);
         }

         if (defaultUser.isInSetup() && defaultUser.getArenaSetup().getSetupStep() instanceof ChatSetupStep var5) {
            event.setCancelled(true);
            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> var5.onChatInput(event.getMessage()));
         }
      }
   }

   private void filterPrivateChatRecipients(Set<Player> set) {
      set.removeIf(player -> {
         DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
         return defaultUser == null ? false : defaultUser.getGamer() instanceof BaseGamer var3 && var3.getGame().getSettings().isChatPrivate();
      });
   }

   private void broadcastWaitingChat(AbstractGame abstractGame, Player player, String text) {
      Context context = this.createChatContext(player.getName(), text);
      String text2 = this.engine.getMessages().getChatWaiting().render(context);
      if (this.engine.hasPlaceholderResolver()) {
         text2 = this.engine.getPlaceholderResolver().resolve(player, text2);
      }

      abstractGame.getGamers().broadcast(text2);
      Bukkit.getConsoleSender().sendMessage(text2);
   }

   private boolean isWaitingPrivateChat(AbstractGame abstractGame) {
      return abstractGame.getPhase() != abstractGame.getPhaseLifecycle().getPlaying() && abstractGame.getSettings().isChatPrivate();
   }

   private Context createChatContext(String text, String text2) {
      return Contexts.ofVariables((VariableProvider) text3 -> {
         if (text3.equals("player")) {
            return text;
         } else {
            return text3.equals("message") ? text2 : null;
         }
      });
   }

   @EventHandler
   public void onPlayerAnimation(PlayerAnimationEvent event) {
      if (event.getAnimationType() == PlayerAnimationType.ARM_SWING) {
         Player player = event.getPlayer();
         if (player.getSpectatorTarget() != null) {
            DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
            if (defaultUser != null && defaultUser.getGamer() instanceof BaseGamer var4 && var4.isActiveSpectator()) {
               var4.openSpectatorMenu();
            }
         }
      }
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent event) {
      if (VersionAdapters.get().isMainHandInteract(this.engine.getPlatform(), event)) {
         Player player = event.getPlayer();
         DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
         if (defaultUser != null) {
            if (defaultUser.getGamer() instanceof BaseGamer var4 && player.getSpectatorTarget() == null && EngineUtils.isRightClick(event.getAction())) {
               this.handleHotbarInteract(defaultUser, var4.getHotbar(), player.getInventory().getHeldItemSlot(), event);
            }

            if (defaultUser.isInSetup()) {
               ArenaSetup arenaSetup = defaultUser.getArenaSetup();
               ItemStack item = VersionAdapters.get().getMainHandItem(this.engine.getPlatform(), player);
               if (item.getType() == Material.DIAMOND_SWORD && arenaSetup.getSetupStep().usesSelectionTool()) {
                  arenaSetup.handleSelection(event.getClickedBlock(), player, event.getAction());
               } else if (EngineUtils.isRightClick(event.getAction())) {
                  this.handleHotbarInteract(defaultUser, arenaSetup.getHotbar(), player.getInventory().getHeldItemSlot(), event);
               }
            }

            Block block = event.getClickedBlock();
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK && VersionAdapters.get().isWallSign(block)) {
               CommandSign commandSign = this.engine.getDisplayManager().getCommandSign(block);
               if (commandSign == null) {
                  return;
               }

               event.setCancelled(true);
               commandSign.executeCommand(player);
            }
         }
      }
   }

   private void handleHotbarInteract(DefaultUser defaultUser, PlayerHotbar playerHotbar, int index, Cancellable cancellable) {
      if (playerHotbar.hasAction(index)) {
         cancellable.setCancelled(true);
         if (System.currentTimeMillis() - defaultUser.getLastInteractionTime() >= 250L) {
            playerHotbar.trigger(index);
            defaultUser.setLastInteractionTime(System.currentTimeMillis());
         }
      }
   }

   @EventHandler
   public void onPlayerCommandPreprocess(PlayerCommandPreprocessEvent event) {
      Player player = event.getPlayer();
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         String text = event.getMessage().substring(1);
         String text2 = text.split(" ")[0].toLowerCase(Locale.ROOT);
         if (text2.equals("rejoin")) {
            event.setCancelled(true);
            this.engine.getGameManagerRegistry().rejoin(defaultUser);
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

         if (!event.isCancelled() && defaultUser.isInSetup() && defaultUser.getArenaSetup().getSetupStep() instanceof ChatSetupStep var8) {
            event.setCancelled(var8.onCommandInput(text));
         }
      }
   }
}
