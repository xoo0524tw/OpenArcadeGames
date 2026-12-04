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
import ro.fr33styler.arcade.api.engine.event.packet.AsyncPacketEntityInteractEvent;
import ro.fr33styler.arcade.api.engine.text.Context;

public class InventoryListener implements Listener {
   private final DefaultEngine a;

   public InventoryListener(DefaultEngine var1) {
      this.a = var1;
   }

   @EventHandler
   public void a(InventoryClickEvent var1) {
      HumanEntity var2 = var1.getWhoClicked();
      DefaultUser var3 = (DefaultUser)this.a.getUsers().a(var2.getUniqueId());
      if (var3 != null) {
         this.a(var3, var1);
         this.b(var3, var1);
         this.c(var3, var1);
      }
   }

   private void a(DefaultUser var1, InventoryClickEvent var2) {
      ArenaSetup var3 = var1.h();
      if (var3 != null && var2.getClickedInventory().equals(var2.getWhoClicked().getInventory()) && var3.b().a(var2.getSlot())) {
         var2.setCancelled(true);
         var1.h().b().b(var2.getSlot());
         var1.toPlayer().closeInventory();
      }
   }

   private void b(DefaultUser var1, InventoryClickEvent var2) {
      if (var1.getGamer() instanceof BaseGamer var3 && var2.getWhoClicked().getInventory().equals(var2.getClickedInventory()) && var3.b().a(var2.getSlot())) {
         var3.b().b(var2.getSlot());
         var2.setCancelled(true);
      }
   }

   private void c(DefaultUser var1, InventoryClickEvent var2) {
      InventoryMenu var3 = var1.c();
      if (var3 != null) {
         if (var2.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            var2.setCancelled(true);
         } else if (var3.a().equals(var2.getClickedInventory())) {
            var2.setCancelled(true);
            var3.a(var1, var2.getSlot());
         } else {
            var2.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(InventoryDragEvent var1) {
      DefaultUser var2 = (DefaultUser)this.a.getUsers().a(var1.getWhoClicked());
      if (var2 != null) {
         Player var3 = var2.toPlayer();
         InventoryMenu var4 = var2.c();
         if (var4 != null) {
            if (var1.getRawSlots().size() == 1) {
               int var5 = (Integer)var1.getRawSlots().iterator().next();
               if (var4.a().equals(this.a(var1.getView(), var5))) {
                  int var6 = var1.getView().convertSlot(var5);
                  if (var4.a(var6)) {
                     var3.setItemOnCursor(var1.getOldCursor());
                     var4.a(var2, (Integer)var1.getInventorySlots().iterator().next());
                     var3.setItemOnCursor((org.bukkit.inventory.ItemStack)null);
                  } else {
                     var1.setCancelled(true);
                  }
               }
            } else {
               var1.setCancelled(true);
            }
         }
      }
   }

   private Inventory a(InventoryView var1, int var2) {
      if (var2 != -999 && var2 != -1) {
         return var2 < var1.getTopInventory().getSize() ? var1.getTopInventory() : var1.getBottomInventory();
      } else {
         return null;
      }
   }

   @EventHandler
   public void a(InventoryCloseEvent var1) {
      HumanEntity var2 = var1.getPlayer();
      DefaultUser var3 = (DefaultUser)this.a.getUsers().a(var2.getUniqueId());
      if (var3 != null && var3.c() != null) {
         var3.d();
      }
   }

   @EventHandler
   public void a(AsyncPacketEntityInteractEvent var1) {
      Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> {
         int var2 = var1.getId();
         Player var3 = var1.getPlayer();
         DefaultUser var4 = (DefaultUser)this.a.getUsers().c(var3);
         if (var4 != null && System.currentTimeMillis() - var4.f() >= 250L) {
            var4.a(System.currentTimeMillis());
            var4.b(var2);
            var4.a(var2);
            this.a.h().a(var2, var3);
         }
      });
   }

   @EventHandler(priority = EventPriority.LOW)
   public void a(PlayerJoinEvent var1) {
      Player var2 = var1.getPlayer();
      DefaultUser var3 = this.a.getUsers().a(var2);

      for (LeaderboardGroup var5 : this.a.h().b().values()) {
         var3.a(var5);
      }

      for (LeaderboardToggle var10 : this.a.h().c()) {
         var3.a(var10);
      }

      this.a.c().d().a(var2.getUniqueId(), var2.getName());

      for (AbstractGameManager var11 : this.a.getGameManagerRegistry()) {
         for (AbstractGame var7 : var11.getSessions().d().values()) {
            if (var7.AAsBlockPartySettings().i()) {
               PlayerVisibility.b(this.a.getPlugin(), var2, var7.getGamers());
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void a(PlayerQuitEvent var1) {
      Player var2 = var1.getPlayer();
      DefaultUser var3 = this.a.getUsers().b(var2);
      if (var3 != null) {
         var3.m().a();
         this.a.h().a().a(var2);
         if (var3.isInGame()) {
            var3.getGamer().leave();
         }
      }
   }

   @EventHandler
   public void a(PlayerChangedWorldEvent var1) {
      Player var2 = var1.getPlayer();
      this.a.h().a().a(var2, var1.getFrom().getUID());
      DefaultUser var3 = (DefaultUser)this.a.getUsers().c(var2);
      if (var3 != null) {
         var3.m().a(var2, var1.getFrom().getUID());
      }
   }

   @EventHandler
   public void a(PlayerDropItemEvent var1) {
      Player var2 = var1.getPlayer();
      DefaultUser var3 = (DefaultUser)this.a.getUsers().c(var2);
      if (var3 != null) {
         ArenaSetup var4 = var3.h();
         if (var4 != null && var4.b().a(var2.getInventory().getHeldItemSlot())) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(AsyncPlayerChatEvent var1) {
      DefaultUser var2 = (DefaultUser)this.a.getUsers().c(var1.getPlayer());
      if (var2 != null) {
         this.a(var1.getRecipients());
         if (!var1.isCancelled() && var2.isInGame() && var2.getGame() instanceof AbstractGame var3 && this.a(var3)) {
            Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> this.a(var3, var1.getPlayer(), var1.getMessage()));
            var1.setCancelled(true);
         }

         if (var2.g() && var2.h().c() instanceof ChatSetupStep var5) {
            var1.setCancelled(true);
            Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> var5.a(var1.getMessage()));
         }
      }
   }

   private void a(Set<Player> var1) {
      var1.removeIf(var1x -> {
         DefaultUser var2 = (DefaultUser)this.a.getUsers().c(var1x);
         return var2 == null ? false : var2.getGamer() instanceof BaseGamer var3 && var3.getGame().AAsBlockPartySettings().h();
      });
   }

   private void a(AbstractGame var1, Player var2, String var3) {
      Context var4 = this.a(var2.getName(), var3);
      String var5 = this.a.g().d().a(var4);
      if (this.a.m()) {
         var5 = this.a.n().a(var2, var5);
      }

      var1.getGamers().a(var5);
      Bukkit.getConsoleSender().sendMessage(var5);
   }

   private boolean a(AbstractGame var1) {
      return var1.getPhase() != var1.getPhaseLifecycle().getPlaying() && var1.AAsBlockPartySettings().h();
   }

   private Context a(String var1, String var2) {
      return Contexts.a((VariableProvider)var2x -> {
         if (var2x.equals("player")) {
            return var1;
         } else {
            return var2x.equals("message") ? var2 : null;
         }
      });
   }

   @EventHandler
   public void a(PlayerAnimationEvent var1) {
      if (var1.getAnimationType() == PlayerAnimationType.ARM_SWING) {
         Player var2 = var1.getPlayer();
         if (var2.getSpectatorTarget() != null) {
            DefaultUser var3 = (DefaultUser)this.a.getUsers().c(var2);
            if (var3 != null && var3.getGamer() instanceof BaseGamer var4 && var4.g()) {
               var4.i();
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      if (this.a.k().a(var1)) {
         Player var2 = var1.getPlayer();
         DefaultUser var3 = (DefaultUser)this.a.getUsers().c(var2);
         if (var3 != null) {
            if (var3.getGamer() instanceof BaseGamer var4 && var2.getSpectatorTarget() == null && EngineUtils.b(var1.getAction())) {
               this.a(var3, var4.b(), var2.getInventory().getHeldItemSlot(), var1);
            }

            if (var3.g()) {
               ArenaSetup var6 = var3.h();
               ItemStack var8 = this.a.k().d(var2);
               if (var8.getType() == Material.DIAMOND_SWORD && var6.c().d()) {
                  var6.a(var1.getClickedBlock(), var2, var1.getAction());
               } else if (EngineUtils.b(var1.getAction())) {
                  this.a(var3, var6.b(), var2.getInventory().getHeldItemSlot(), var1);
               }
            }

            Block var7 = var1.getClickedBlock();
            if (var1.getAction() == Action.RIGHT_CLICK_BLOCK && var7 != null && var7.getType() == Material.WALL_SIGN) {
               CommandSign var9 = this.a.h().a(var7);
               if (var9 == null) {
                  return;
               }

               var1.setCancelled(true);
               var9.a(var2);
            }
         }
      }
   }

   private void a(DefaultUser var1, PlayerHotbar var2, int var3, Cancellable var4) {
      if (var2.a(var3)) {
         var4.setCancelled(true);
         if (System.currentTimeMillis() - var1.f() >= 250L) {
            var2.b(var3);
            var1.a(System.currentTimeMillis());
         }
      }
   }

   @EventHandler
   public void a(PlayerCommandPreprocessEvent var1) {
      Player var2 = var1.getPlayer();
      DefaultUser var3 = (DefaultUser)this.a.getUsers().c(var2);
      if (var3 != null) {
         String var4 = var1.getMessage().substring(1);
         String var5 = var4.split(" ")[0].toLowerCase(Locale.ROOT);
         if (var5.equals("rejoin")) {
            var1.setCancelled(true);
            this.a.getGameManagerRegistry().a(var3);
         } else if (var3.isInGame() && var3.getGame() instanceof AbstractGame var6) {
            boolean var9 = var2.hasPermission(var6.getManager().getId() + ".admin") || var2.hasPermission(var6.getManager().getId() + ".moderator");
            if (var5.equals("leave")) {
               var1.setCancelled(true);
               var3.getGamer().leave();
               var2.sendMessage(this.a.g().e());
            } else if (!var9 && !var6.AAsBlockPartySettings().m().contains(var5)) {
               var1.setCancelled(true);
               var2.sendMessage(this.a.g().b());
            } else if (var5.equals("start") && var9) {
               var1.setCancelled(true);
               var6.a(var2);
            }
         }

         if (!var1.isCancelled() && var3.g() && var3.h().c() instanceof ChatSetupStep var8) {
            var1.setCancelled(var8.b(var4));
         }
      }
   }
}
