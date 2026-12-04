package ro.fr33styler.arcade.engine.game.listener;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerPickupArrowEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class GameActionListener implements Listener {
   private final DefaultEngine a;

   public GameActionListener(DefaultEngine var1) {
      this.a = var1;
   }

   @EventHandler
   public void a(PlayerSwapHandItemsEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.CLICK)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityDamageEvent var1) {
      Entity var2 = var1.getEntity();
      if (this.a(var2, GameAction.DAMAGE)) {
         var1.setCancelled(true);
         var2.setFireTicks(0);
      }

      DefaultUser var3 = (DefaultUser)this.a.getUsers().a(var2.getUniqueId());
      if (var3 != null && var3.isInGame() && var1.getCause() == DamageCause.CRAMMING) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent var1) {
      Entity var2 = var1.getDamager();
      if (var2 instanceof Projectile var3 && var3.getShooter() instanceof Entity var4) {
         var2 = var4;
      }

      if (this.a(var2, GameAction.ATTACK)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityRegainHealthEvent var1) {
      if (this.a(var1.getEntity(), GameAction.HEALTH_REGAIN)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerDropItemEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.ITEM_DROP)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityPickupItemEvent var1) {
      if (this.a(var1.getEntity(), GameAction.ITEM_PICKUP)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerPickupArrowEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.ITEM_PICKUP)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(FoodLevelChangeEvent var1) {
      if (this.a(var1.getEntity(), GameAction.HUNGER)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(BlockPlaceEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.BLOCK_PLACE)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(BlockBreakEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.BLOCK_BREAK)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.INTERACT)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractEntityEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.ENTITY_INTERACT) && var1.getRightClicked().getType() != EntityType.PLAYER) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractAtEntityEvent var1) {
      if (this.a(var1.getPlayer(), GameAction.ENTITY_INTERACT)) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(InventoryClickEvent var1) {
      if (this.a(var1.getWhoClicked(), GameAction.CLICK)) {
         var1.setCancelled(true);
      }
   }

   private boolean a(Entity var1, GameAction var2) {
      DefaultUser var3 = (DefaultUser)this.a.getUsers().a(var1.getUniqueId());
      if (var3 != null && var3.isInGame() && var3.getGamer() instanceof BaseGamer var4) {
         AbstractGame var7 = var4.getGame();
         return !var4.f() && var7.getPhase() == var7.getPhaseLifecycle().getPlaying() ? var7 instanceof GameEventHandler var6 && var6.a().contains(var2) : true;
      } else {
         return false;
      }
   }
}
