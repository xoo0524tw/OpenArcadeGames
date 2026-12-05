package ro.fr33styler.arcade.game.bomblobbers.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.block.physics.BlockPhysics;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BombLobbersListener extends GameListener {
   public BombLobbersListener(BombLobbersManager bombLobbersManager) {
      super(bombLobbersManager);
   }

   @EventHandler
   public void onEntityDamage(EntityDamageEvent event) {
      if (this.getActiveGamer(event.getEntity(), BombLobbersGamer.class) != null && event.getCause() != DamageCause.CUSTOM) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerToggleFlight(PlayerToggleFlightEvent event) {
      Player player = event.getPlayer();
      BombLobbersGamer bombLobbersGamer = this.getActiveGamer(player, BombLobbersGamer.class);
      if (bombLobbersGamer != null && !bombLobbersGamer.isSpectator()) {
         event.setCancelled(true);
         player.setAllowFlight(false);
         player.setFlying(false);
         ItemStack item = player.getInventory().getItem(0);
         if (item != null && item.getAmount() > 0) {
            BombLobbersGame bombLobbersGame = bombLobbersGamer.getGame();
            item.setAmount(item.getAmount() - 1);
            player.getInventory().setItem(0, item.getAmount() == 0 ? null : item);
            bombLobbersGamer.setTntCooldownTicks(bombLobbersGame.getSettings().getTntReplenishCooldown());
            VersionAdapters.get().spawnParticle(player, ArcadeParticle.EXPLOSION_LARGE, player.getLocation(), 5);
            VersionAdapters.get().playSound(player, ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
            player.setVelocity(player.getLocation().getDirection().multiply(bombLobbersGame.getSettings().getDoubleJumpDistance()).setY(bombLobbersGame.getSettings().getDoubleJumpHeight()));
         }
      }
   }

   @EventHandler
   public void onExplosionPrime(ExplosionPrimeEvent event) {
      if (event.getEntityType() == EntityType.PRIMED_TNT) {
         TNTPrimed tNTPrimed = (TNTPrimed)event.getEntity();
         BombLobbersGamer bombLobbersGamer = this.getActiveGamer(tNTPrimed.getSource(), BombLobbersGamer.class);
         if (bombLobbersGamer == null) {
            return;
         }

         event.setRadius(bombLobbersGamer.getGame().getSettings().getTntExplosionRadius());
      }
   }

   @EventHandler
   public void onEntityExplode(EntityExplodeEvent event) {
      if (event.getEntityType() == EntityType.PRIMED_TNT) {
         TNTPrimed tNTPrimed = (TNTPrimed)event.getEntity();
         BombLobbersGamer bombLobbersGamer = this.getActiveGamer(tNTPrimed.getSource(), BombLobbersGamer.class);
         if (bombLobbersGamer == null) {
            return;
         }

         BombLobbersGame bombLobbersGame = bombLobbersGamer.getGame();
         if (bombLobbersGame.getPhase() != bombLobbersGame.getPhaseLifecycle().getPlaying()) {
            event.setCancelled(true);
         } else if (bombLobbersGame.getThrownTntEntities().remove(tNTPrimed.getUniqueId()) != null) {
            if (bombLobbersGamer.getTeam().getSettings().getPlayZone().contains(event.getLocation())) {
               event.setCancelled(true);
            } else {
               for (BombLobbersGamer bombLobbersGamer2 : bombLobbersGame.getGamers()) {
                  if (bombLobbersGamer2.getTeam() != bombLobbersGamer.getTeam() && !bombLobbersGamer2.isActiveSpectator()) {
                     Player player = bombLobbersGamer2.toPlayer();
                     if (tNTPrimed.getWorld() == player.getWorld()) {
                        double doubleVal = tNTPrimed.getLocation().distanceSquared(player.getLocation());
                        if (!(doubleVal > 16.0)) {
                           if (bombLobbersGamer2.toPlayer().getHealth() <= 16.0 - doubleVal) {
                              player.damage(0.0);
                              bombLobbersGamer2.setSpectator(true);
                              bombLobbersGame.getSpectatorTeam().addEntry(bombLobbersGamer2.getName());
                              bombLobbersGamer2.teleport(bombLobbersGame.getMap().getSpectator());
                              bombLobbersGamer.setKills(bombLobbersGamer.getKills() + 1);
                              bombLobbersGamer.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
                              Context context = Contexts.withVariables(bombLobbersGamer2, text -> text.equals("killer") ? bombLobbersGamer.getName() : null);
                              bombLobbersGame.getGamers().broadcast(bombLobbersGame.getMessages().getPlayerKilled(), context);
                           } else {
                              bombLobbersGamer2.toPlayer().damage(16.0 - doubleVal);
                           }
                        }
                     }
                  }
               }

               event.blockList().forEach(block -> {
                  if (!block.isEmpty()) {
                     BlockPhysics.forEachDependent(block, var1xx -> {
                        bombLobbersGame.getRollbackQueue().add(var1xx.getState());
                        var1xx.setType(Material.AIR);
                     });
                  }
               });
               event.blockList().clear();
               bombLobbersGame.checkWinCondition();
            }
         }
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent event) {
      Location location = event.getTo();
      if (location != null && !Locations.isSameBlock(location, event.getFrom())) {
         Player player = event.getPlayer();
         BombLobbersGamer bombLobbersGamer = this.getActiveGamer(player, BombLobbersGamer.class);
         if (bombLobbersGamer == null) {
            return;
         }

         BombLobbersGame bombLobbersGame = bombLobbersGamer.getGame();
         if (bombLobbersGamer.isSpectator()) {
            if (!bombLobbersGame.getMap().getPlayZone().contains(location)) {
               event.setTo(bombLobbersGame.getMap().getSpectator());
               player.setFlying(true);
            }
         } else if (bombLobbersGamer.getTeam().getSettings().getPlayZone().contains(location)) {
            if (player.getInventory().getItem(0) != null && location.getBlock().getRelative(BlockFace.DOWN).isEmpty()) {
               player.setAllowFlight(true);
            }
         } else {
            bombLobbersGamer.setSpectator(true);
            bombLobbersGame.getSpectatorTeam().addEntry(bombLobbersGamer.getName());
            event.setTo(bombLobbersGame.getMap().getSpectator());
            bombLobbersGame.getGamers().broadcast(bombLobbersGame.getMessages().getPlayerKilledByBorder(), bombLobbersGamer);
            bombLobbersGame.checkWinCondition();
         }
      }
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent event) {
      if (!EngineUtils.isRightClick(event.getAction())) {
         return;
      }

      Player player = event.getPlayer();
      BombLobbersGamer bombLobbersGamer = this.getActiveGamer(player, BombLobbersGamer.class);
      if (bombLobbersGamer == null || bombLobbersGamer.isSpectator()) {
         return;
      }

      if (!VersionAdapters.get().isMainHandInteract(bombLobbersGamer.getGame().getEngine().getPlatform(), event)) {
         return;
      }

      BombLobbersGame bombLobbersGame = bombLobbersGamer.getGame();
      if (player.getInventory().getHeldItemSlot() == 0) {
         ItemStack item = player.getInventory().getItem(0);
         if (item != null && item.getAmount() > 0) {
            item.setAmount(item.getAmount() - 1);
            player.getInventory().setItem(0, item.getAmount() == 0 ? null : item);
            bombLobbersGamer.setTntCooldownTicks(bombLobbersGame.getSettings().getTntReplenishCooldown());
            Vector vector = player.getEyeLocation().getDirection().multiply(bombLobbersGame.getSettings().getTntLaunchSpeed());
            TNTPrimed tNTPrimed = bombLobbersGame.getManager().getTntFactory().spawnTnt(player, bombLobbersGamer.getTeam().getTeamColor().getColor(), vector);
            tNTPrimed.setFuseTicks(60);
            bombLobbersGame.getThrownTntEntities().put(tNTPrimed.getUniqueId(), tNTPrimed);
         }
      }
   }
}
