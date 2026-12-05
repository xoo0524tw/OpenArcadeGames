package ro.fr33styler.arcade.game.splegg.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.world.block.BlockFloodFill;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;

import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class SpleggListener extends GameListener {
   private final SpleggManager spleggManager;

   public SpleggListener(SpleggManager manager22) {
      super(manager22);
      this.spleggManager = manager22;
   }

   @EventHandler
   public void onEntitySpawn(EntitySpawnEvent event) {
      if (event.getEntityType() == EntityType.CHICKEN) {
         for (SpleggGame spleggGame : this.spleggManager.getSessions().getGames().values()) {
            if (spleggGame.getMap().getPlayZone().contains(event.getLocation())) {
               event.setCancelled(true);
               break;
            }
         }
      }
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent event) {
      if (VersionAdapters.get().isMainHandInteract(this.spleggManager.getEngine().getPlatform(), event) && EngineUtils.isRightClick(event.getAction())) {
         Player player = event.getPlayer();
         SpleggGamer spleggGamer = this.getActiveGamer(player, SpleggGamer.class);
         if (spleggGamer != null && !spleggGamer.isSpectator() && player.getInventory().getHeldItemSlot() == 0) {
            spleggGamer.setEggBurstRemaining(spleggGamer.getGame().getSettings().getEggBurst());
         }
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      SpleggGamer spleggGamer = this.getActiveGamer(player, SpleggGamer.class);
      if (spleggGamer != null && location != null && !Locations.isSameBlock(event.getFrom(), location)) {
         SpleggGame spleggGame = spleggGamer.getGame();
         if (!spleggGame.getMap().getPlayZone().contains(location)) {
            if (spleggGamer.isSpectator()) {
               player.setFlying(true);
               event.setTo(spleggGame.getMap().getSpectator());
            } else {
               spleggGamer.eliminate();
            }
         }
      }
   }

   @EventHandler
   public void onProjectileHit(ProjectileHitEvent event) {
      Projectile projectile = event.getEntity();
      if (event.getEntityType() == EntityType.EGG && projectile.getShooter() instanceof Player var3) {
         SpleggGamer spleggGamer = this.getActiveGamer(var3, SpleggGamer.class);
         if (spleggGamer == null || spleggGamer.isSpectator()) {
            return;
         }

         SpleggGame spleggGame = spleggGamer.getGame();
         Block block = VersionAdapters.get().getProjectileHitBlock(event);
         if (block != null && spleggGame.getMap().getPlayZone().contains(block)) {
            projectile.remove();
            Location location = block.getLocation();
            if (block.getType() == Material.TNT) {
               VersionAdapters.get().spawnParticle(var3.getWorld(), ArcadeParticle.EXPLOSION_HUGE, location, 10, 0.0, 0.0, 0.0, 0.0);
               VersionAdapters.get().playSound(var3.getWorld(), location, ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
               BlockFloodFill.forEachInRadius(4, block, block2 -> {
                  spleggGame.getRollbackQueue().add(block2.getState());
                  block2.setType(Material.AIR);
                  spleggGamer.setBrokenBlocks(spleggGamer.getBrokenBlocks() + 1);
               });
            } else {
               spleggGame.getRollbackQueue().add(block.getState());
               block.setType(Material.AIR);
               spleggGamer.setBrokenBlocks(spleggGamer.getBrokenBlocks() + 1);
               if (spleggGame.getSettings().isParticleEffect()) {
                  var3.getWorld().playEffect(location, Effect.MOBSPAWNER_FLAMES, 5);
               }

               if (spleggGame.getSettings().isSoundEffect()) {
                  VersionAdapters.get().playSound(var3.getWorld(), location, ArcadeSound.CHICKEN_EGG, 0.7F, 1.0F);
               }

               VersionAdapters.get().spawnParticle(var3.getWorld(), ArcadeParticle.SMOKE_LARGE, location, 30, 0.3, 0.3, 0.3, 0.0);
            }
         }
      }
   }
}
