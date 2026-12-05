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
         entity -> this.a(entity, GameAction.ITEM_PICKUP),
         player -> this.a(player, GameAction.ITEM_PICKUP),
         player -> this.a(player, GameAction.CLICK)
      );
   }

   @EventHandler
   public void a(EntityDamageEvent event) {
      Entity entity = event.getEntity();
      if (this.a(entity, GameAction.DAMAGE)) {
         event.setCancelled(true);
         entity.setFireTicks(0);
      }

      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(entity.getUniqueId());
      if (defaultUser != null && defaultUser.isInGame() && VersionAdapters.get().isCrammingDamage(this.engine.getPlatform(), event)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent event) {
      Entity entity = event.getDamager();
      if (entity instanceof Projectile var3 && var3.getShooter() instanceof Entity var4) {
         entity = var4;
      }

      if (this.a(entity, GameAction.ATTACK)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityRegainHealthEvent event) {
      if (this.a(event.getEntity(), GameAction.HEALTH_REGAIN)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerDropItemEvent event) {
      if (this.a(event.getPlayer(), GameAction.ITEM_DROP)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(FoodLevelChangeEvent event) {
      if (this.a(event.getEntity(), GameAction.HUNGER)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(BlockPlaceEvent event) {
      if (this.a(event.getPlayer(), GameAction.BLOCK_PLACE)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(BlockBreakEvent event) {
      if (this.a(event.getPlayer(), GameAction.BLOCK_BREAK)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent event) {
      if (this.a(event.getPlayer(), GameAction.INTERACT)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractEntityEvent event) {
      if (this.a(event.getPlayer(), GameAction.ENTITY_INTERACT) && event.getRightClicked().getType() != EntityType.PLAYER) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractAtEntityEvent event) {
      if (this.a(event.getPlayer(), GameAction.ENTITY_INTERACT)) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(InventoryClickEvent event) {
      if (this.a(event.getWhoClicked(), GameAction.CLICK)) {
         event.setCancelled(true);
      }
   }

   public boolean a(Entity entity, GameAction gameAction) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().a(entity.getUniqueId());
      if (defaultUser != null && defaultUser.isInGame() && defaultUser.getGamer() instanceof BaseGamer var4) {
         AbstractGame abstractGame = var4.getGame();
         return !var4.f() && abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getPlaying() ? abstractGame instanceof GameEventHandler var6 && var6.getBlockedActions().contains(gameAction) : true;
      } else {
         return false;
      }
   }
}
