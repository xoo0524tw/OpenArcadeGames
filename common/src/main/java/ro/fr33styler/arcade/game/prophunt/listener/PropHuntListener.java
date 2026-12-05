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
   private final PropHuntManager manager2;

   public PropHuntListener(PropHuntManager manager22) {
      super(manager22);
      this.manager2 = manager22;
   }

   @EventHandler
   public void a(ProjectileHitEvent event) {
      if (event.getEntity().getShooter() instanceof Player var2 && this.a(var2, PropHuntGamer.class) != null) {
         event.getEntity().remove();
      }
   }

   @EventHandler
   public void a(EntityDamageEvent event) {
      if (event.getCause() != DamageCause.CUSTOM && this.a(event.getEntity(), PropHuntGamer.class) != null) {
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent event) {
      if (event.getDamager() instanceof Projectile var2 && var2.getShooter() instanceof Player var3) {
         PropHuntGamer propHuntGamer = this.a(var3, PropHuntGamer.class);
         if (propHuntGamer == null || propHuntGamer.f()) {
            return;
         }

         PropHuntGame propHuntGame = propHuntGamer.getGame();
         if (propHuntGamer.getTeam6() != propHuntGame.getTeam2()) {
            event.setCancelled(true);
            return;
         }

         PropHuntGamer propHuntGamer2 = this.a(event.getEntity(), PropHuntGamer.class);
         if (propHuntGamer2 == null) {
            PropHuntProp propHuntProp = propHuntGame.a(event.getEntity().getLocation());
            if (propHuntProp != null && propHuntProp.getOwner() != null) {
               propHuntGamer2 = this.a(propHuntProp.getOwner(), PropHuntGamer.class);
            }
         }

         if (propHuntGamer2 == null || propHuntGamer2.f()) {
            return;
         }

         event.setCancelled(true);
         propHuntGamer.a(propHuntGamer2, 2.0);
      }
   }

   @EventHandler
   public void b(EntityDamageByEntityEvent event) {
      if (event.getDamager() instanceof Player var2) {
         PropHuntGamer propHuntGamer = this.a(var2, PropHuntGamer.class);
         if (propHuntGamer == null || propHuntGamer.f()) {
            return;
         }

         PropHuntGame propHuntGame = propHuntGamer.getGame();
         if (propHuntGamer.getTeam6() == propHuntGame.getTeam4()) {
            propHuntGamer.x();
         }

         if (propHuntGamer.getTeam6() == propHuntGame.getTeam4() || propHuntGamer.v() > 0) {
            event.setCancelled(true);
            return;
         }

         PropHuntProp propHuntProp = propHuntGame.b(var2.getEyeLocation());
         if (propHuntProp == null || propHuntProp.getOwner() == null) {
            event.setCancelled(true);
            return;
         }

         PropHuntGamer propHuntGamer2 = (PropHuntGamer)propHuntGame.getGamers().c(propHuntProp.getOwner());
         if (propHuntGamer2 == null) {
            return;
         }

         event.setCancelled(true);
         propHuntGamer.a(propHuntGamer2, 2.0);
      }
   }

   @EventHandler
   public void a(AsyncPacketEntityInteractEvent event) {
      Bukkit.getScheduler().runTask(this.manager2.getEngine().getPlugin(), () -> {
         Player player = event.getPlayer();
         PropHuntGamer propHuntGamer = this.a(player, PropHuntGamer.class);
         if (propHuntGamer != null && !propHuntGamer.f()) {
            PropHuntGame propHuntGame = propHuntGamer.getGame();

            for (PropHuntInspectionMarker propHuntInspectionMarker : propHuntGamer.getMap34().values()) {
               if (propHuntInspectionMarker.getHologramEntity().getEntity().getEntityId() == event.getId()) {
                  if (event.isAttack()) {
                     PropHuntProp propHuntProp = propHuntGame.b(player.getEyeLocation());
                     if (propHuntProp == null || propHuntProp.getOwner() == null || propHuntGamer.getTeam6() != propHuntGame.getTeam2()) {
                        return;
                     }

                     PropHuntGamer propHuntGamer2 = (PropHuntGamer)propHuntGame.getGamers().c(propHuntProp.getOwner());
                     if (propHuntGamer2 != null) {
                        if (propHuntGamer2.u() > 0) {
                           player.leaveVehicle();
                        }

                        propHuntGamer.a(propHuntGamer2, 2.0);
                     }
                  } else {
                     propHuntGamer.y();
                  }
                  break;
               }
            }

            return;
         }
      });
   }

   @EventHandler
   public void b(PlayerInteractAtEntityEvent event) {
      Player player = event.getPlayer();
      PropHuntGamer propHuntGamer = this.a(player, PropHuntGamer.class);
      if (propHuntGamer != null && !propHuntGamer.f() && VersionAdapters.get().isMainHandInteract(this.manager2.getEngine().getPlatform(), event)) {
         propHuntGamer.y();
         event.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      PropHuntGamer propHuntGamer = this.a(player, PropHuntGamer.class);
      if (propHuntGamer != null && !propHuntGamer.f()) {
         if (!VersionAdapters.get().isMainHandInteract(this.manager2.getEngine().getPlatform(), event)) {
            event.setCancelled(true);
         } else {
            if (System.currentTimeMillis() - propHuntGamer.toUser().f() > 100L) {
               if (EngineUtils.a(event.getAction())) {
                  propHuntGamer.x();
               } else if (EngineUtils.b(event.getAction())) {
                  propHuntGamer.y();
               }

               propHuntGamer.toUser().a(System.currentTimeMillis());
            }

            if (event.getMaterial() != Material.BOW) {
               event.setCancelled(true);
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      PropHuntGamer propHuntGamer = this.a(player, PropHuntGamer.class);
      if (propHuntGamer != null && location != null && !Locations.a(location, event.getFrom())) {
         PropHuntGame propHuntGame = propHuntGamer.getGame();
         if (propHuntGamer.f()) {
            if (!propHuntGame.getMap().getPlayZone().a(location)) {
               player.setFlying(true);
               propHuntGamer.a(propHuntGame.getMap().getSpectator());
            }
         } else if (propHuntGamer.getTeam6() == propHuntGame.getTeam4()) {
            PropHuntProp propHuntProp = propHuntGamer.getProp();
            List list = (List)propHuntGame.x().get(propHuntProp.getUniqueId());
            if (list == null) {
               return;
            }

            for (UUID uuid : new ArrayList<UUID>(list)) {
               PropHuntGamer propHuntGamer2 = (PropHuntGamer)propHuntGame.getGamers().a(uuid);
               if (propHuntGamer2 != null) {
                  PropHuntInspectionMarker propHuntInspectionMarker = (PropHuntInspectionMarker)propHuntGamer2.getMap34().get(propHuntProp.getUniqueId());
                  if (propHuntInspectionMarker != null) {
                     propHuntGamer2.a(propHuntProp.getUniqueId(), propHuntInspectionMarker);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void a(EntityDismountEvent event) {
      PropHuntGamer propHuntGamer = this.a(event.getEntity(), PropHuntGamer.class);
      if (propHuntGamer != null && !propHuntGamer.f()) {
         PropHuntProp propHuntProp = (PropHuntProp)propHuntGamer.getGame().s().get(event.getDismounted().getUniqueId());
         if (propHuntProp != null) {
            propHuntGamer.f(0);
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
