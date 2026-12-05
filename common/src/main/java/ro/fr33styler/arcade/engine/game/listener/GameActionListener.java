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
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class GameActionListener implements Listener {
   private final DefaultEngine engine;

   public GameActionListener(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public void registerExtraListeners() {
      VersionAdapters.get().registerExtraActionListeners(
         this.engine.getPlugin(),
         entity -> this.isActionBlocked(entity, GameAction.ITEM_PICKUP),
         player -> this.isActionBlocked(player, GameAction.ITEM_PICKUP),
         player -> this.isActionBlocked(player, GameAction.CLICK)
      );
   }

   @EventHandler
   public void onEntityDamage(EntityDamageEvent event) {
      Entity entity = event.getEntity();
      if (this.isActionBlocked(entity, GameAction.DAMAGE)) {
         event.setCancelled(true);
         entity.setFireTicks(0);
      }

      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(entity.getUniqueId());
      if (defaultUser != null && defaultUser.isInGame() && VersionAdapters.get().isCrammingDamage(this.engine.getPlatform(), event)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
      Entity entity = event.getDamager();
      if (entity instanceof Projectile var3 && var3.getShooter() instanceof Entity var4) {
         entity = var4;
      }

      if (this.isActionBlocked(entity, GameAction.ATTACK)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onEntityRegainHealth(EntityRegainHealthEvent event) {
      if (this.isActionBlocked(event.getEntity(), GameAction.HEALTH_REGAIN)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerDropItem(PlayerDropItemEvent event) {
      if (this.isActionBlocked(event.getPlayer(), GameAction.ITEM_DROP)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onFoodLevelChange(FoodLevelChangeEvent event) {
      if (this.isActionBlocked(event.getEntity(), GameAction.HUNGER)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onBlockPlace(BlockPlaceEvent event) {
      if (this.isActionBlocked(event.getPlayer(), GameAction.BLOCK_PLACE)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onBlockBreak(BlockBreakEvent event) {
      if (this.isActionBlocked(event.getPlayer(), GameAction.BLOCK_BREAK)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent event) {
      if (this.isActionBlocked(event.getPlayer(), GameAction.INTERACT)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
      if (this.isActionBlocked(event.getPlayer(), GameAction.ENTITY_INTERACT) && event.getRightClicked().getType() != EntityType.PLAYER) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerInteractAtEntity(PlayerInteractAtEntityEvent event) {
      if (this.isActionBlocked(event.getPlayer(), GameAction.ENTITY_INTERACT)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onInventoryClick(InventoryClickEvent event) {
      if (this.isActionBlocked(event.getWhoClicked(), GameAction.CLICK)) {
         event.setCancelled(true);
      }
   }

   public boolean isActionBlocked(Entity entity, GameAction gameAction) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(entity.getUniqueId());
      if (defaultUser != null && defaultUser.isInGame() && defaultUser.getGamer() instanceof BaseGamer var4) {
         AbstractGame abstractGame = var4.getGame();
         return !var4.isSpectator() && abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getPlaying() ? abstractGame instanceof GameEventHandler var6 && var6.getBlockedActions().contains(gameAction) : true;
      } else {
         return false;
      }
   }
}
