package ro.fr33styler.arcade.game.prophunt.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntInspectionMarker;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.spigotmc.event.entity.EntityDismountEvent;
import ro.fr33styler.arcade.api.engine.event.packet.AsyncPacketEntityInteractEvent;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class PropHuntListener extends GameListener {
   private final PropHuntManager propHuntManager;

   public PropHuntListener(PropHuntManager manager22) {
      super(manager22);
      this.propHuntManager = manager22;
   }

   @EventHandler
   public void onProjectileHit(ProjectileHitEvent event) {
      if (event.getEntity().getShooter() instanceof Player var2 && this.getActiveGamer(var2, PropHuntGamer.class) != null) {
         event.getEntity().remove();
      }
   }

   @EventHandler
   public void onEntityDamage(EntityDamageEvent event) {
      if (event.getCause() != DamageCause.CUSTOM && this.getActiveGamer(event.getEntity(), PropHuntGamer.class) != null) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onEntityDamageByProjectile(EntityDamageByEntityEvent event) {
      if (event.getDamager() instanceof Projectile var2 && var2.getShooter() instanceof Player var3) {
         PropHuntGamer propHuntGamer = this.getActiveGamer(var3, PropHuntGamer.class);
         if (propHuntGamer == null || propHuntGamer.isSpectator()) {
            return;
         }

         PropHuntGame propHuntGame = propHuntGamer.getGame();
         if (propHuntGamer.getTeam() != propHuntGame.getSeekerTeam()) {
            event.setCancelled(true);
            return;
         }

         PropHuntGamer propHuntGamer2 = this.getActiveGamer(event.getEntity(), PropHuntGamer.class);
         if (propHuntGamer2 == null) {
            PropHuntProp propHuntProp = propHuntGame.findPropAt(event.getEntity().getLocation());
            if (propHuntProp != null && propHuntProp.getOwner() != null) {
               propHuntGamer2 = this.getActiveGamer(propHuntProp.getOwner(), PropHuntGamer.class);
            }
         }

         if (propHuntGamer2 == null || propHuntGamer2.isSpectator()) {
            return;
         }

         event.setCancelled(true);
         propHuntGamer.damageHider(propHuntGamer2, 2.0);
      }
   }

   @EventHandler
   public void onEntityDamageByPlayer(EntityDamageByEntityEvent event) {
      if (event.getDamager() instanceof Player var2) {
         PropHuntGamer propHuntGamer = this.getActiveGamer(var2, PropHuntGamer.class);
         if (propHuntGamer == null || propHuntGamer.isSpectator()) {
            return;
         }

         PropHuntGame propHuntGame = propHuntGamer.getGame();
         if (propHuntGamer.getTeam() == propHuntGame.getHiderTeam()) {
            propHuntGamer.handleLeftClick();
         }

         if (propHuntGamer.getTeam() == propHuntGame.getHiderTeam() || propHuntGamer.getStunTimer() > 0) {
            event.setCancelled(true);
            return;
         }

         PropHuntProp propHuntProp = propHuntGame.raycastProp(var2.getEyeLocation());
         if (propHuntProp == null || propHuntProp.getOwner() == null) {
            event.setCancelled(true);
            return;
         }

         PropHuntGamer propHuntGamer2 = (PropHuntGamer)propHuntGame.getGamers().c(propHuntProp.getOwner());
         if (propHuntGamer2 == null) {
            return;
         }

         event.setCancelled(true);
         propHuntGamer.damageHider(propHuntGamer2, 2.0);
      }
   }

   @EventHandler
   public void onAsyncPacketEntityInteract(AsyncPacketEntityInteractEvent event) {
      Bukkit.getScheduler().runTask(this.propHuntManager.getEngine().getPlugin(), () -> {
         Player player = event.getPlayer();
         PropHuntGamer propHuntGamer = this.getActiveGamer(player, PropHuntGamer.class);
         if (propHuntGamer != null && !propHuntGamer.isSpectator()) {
            PropHuntGame propHuntGame = propHuntGamer.getGame();

            for (PropHuntInspectionMarker propHuntInspectionMarker : propHuntGamer.getInspectionMarkers().values()) {
               if (propHuntInspectionMarker.getHologramEntity().getEntity().getEntityId() == event.getId()) {
                  if (event.isAttack()) {
                     PropHuntProp propHuntProp = propHuntGame.raycastProp(player.getEyeLocation());
                     if (propHuntProp == null || propHuntProp.getOwner() == null || propHuntGamer.getTeam() != propHuntGame.getSeekerTeam()) {
                        return;
                     }

                     PropHuntGamer propHuntGamer2 = (PropHuntGamer)propHuntGame.getGamers().c(propHuntProp.getOwner());
                     if (propHuntGamer2 != null) {
                        if (propHuntGamer2.getCamouflageTimer() > 0) {
                           player.leaveVehicle();
                        }

                        propHuntGamer.damageHider(propHuntGamer2, 2.0);
                     }
                  } else {
                     propHuntGamer.handleRightClick();
                  }
                  break;
               }
            }

            return;
         }
      });
   }

   @EventHandler
   public void onPropInteractAtEntity(PlayerInteractAtEntityEvent event) {
      Player player = event.getPlayer();
      PropHuntGamer propHuntGamer = this.getActiveGamer(player, PropHuntGamer.class);
      if (propHuntGamer != null && !propHuntGamer.isSpectator() && VersionAdapters.get().isMainHandInteract(this.propHuntManager.getEngine().getPlatform(), event)) {
         propHuntGamer.handleRightClick();
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      PropHuntGamer propHuntGamer = this.getActiveGamer(player, PropHuntGamer.class);
      if (propHuntGamer != null && !propHuntGamer.isSpectator()) {
         if (!VersionAdapters.get().isMainHandInteract(this.propHuntManager.getEngine().getPlatform(), event)) {
            event.setCancelled(true);
         } else {
            if (System.currentTimeMillis() - propHuntGamer.toUser().getLastInteractionTime() > 100L) {
               if (EngineUtils.isLeftClick(event.getAction())) {
                  propHuntGamer.handleLeftClick();
               } else if (EngineUtils.isRightClick(event.getAction())) {
                  propHuntGamer.handleRightClick();
               }

               propHuntGamer.toUser().setLastInteractionTime(System.currentTimeMillis());
            }

            if (event.getMaterial() != Material.BOW) {
               event.setCancelled(true);
            }
         }
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      PropHuntGamer propHuntGamer = this.getActiveGamer(player, PropHuntGamer.class);
      if (propHuntGamer != null && location != null && !Locations.isSameBlock(location, event.getFrom())) {
         PropHuntGame propHuntGame = propHuntGamer.getGame();
         if (propHuntGamer.isSpectator()) {
            if (!propHuntGame.getMap().getPlayZone().contains(location)) {
               player.setFlying(true);
               propHuntGamer.teleport(propHuntGame.getMap().getSpectator());
            }
         } else if (propHuntGamer.getTeam() == propHuntGame.getHiderTeam()) {
            PropHuntProp propHuntProp = propHuntGamer.getProp();
            List list = (List)propHuntGame.getPropInspectors().get(propHuntProp.getUniqueId());
            if (list == null) {
               return;
            }

            for (UUID uuid : new ArrayList<UUID>(list)) {
               PropHuntGamer propHuntGamer2 = (PropHuntGamer)propHuntGame.getGamers().a(uuid);
               if (propHuntGamer2 != null) {
                  PropHuntInspectionMarker propHuntInspectionMarker = (PropHuntInspectionMarker)propHuntGamer2.getInspectionMarkers().get(propHuntProp.getUniqueId());
                  if (propHuntInspectionMarker != null) {
                     propHuntGamer2.removeInspectionMarker(propHuntProp.getUniqueId(), propHuntInspectionMarker);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onEntityDismount(EntityDismountEvent event) {
      PropHuntGamer propHuntGamer = this.getActiveGamer(event.getEntity(), PropHuntGamer.class);
      if (propHuntGamer != null && !propHuntGamer.isSpectator()) {
         PropHuntProp propHuntProp = (PropHuntProp)propHuntGamer.getGame().getProps().get(event.getDismounted().getUniqueId());
         if (propHuntProp != null) {
            propHuntGamer.setCamouflageTimer(0);
            Player player = propHuntGamer.toPlayer();
            player.setExp(0.0F);
            player.setLevel(0);
            player.setAllowFlight(false);
            player.getWorld().playEffect(player.getLocation(), Effect.STEP_SOUND, propHuntProp.getItem().getType());
            propHuntProp.getLocation().getBlock().setType(Material.AIR);
         }
      }
   }
}
