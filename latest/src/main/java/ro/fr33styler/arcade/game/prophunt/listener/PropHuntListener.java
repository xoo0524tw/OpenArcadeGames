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
import org.bukkit.inventory.EquipmentSlot;
import org.spigotmc.event.entity.EntityDismountEvent;
import ro.fr33styler.arcade.api.engine.event.packet.AsyncPacketEntityInteractEvent;

public class PropHuntListener extends GameListener {
   private final PropHuntManager a;

   public PropHuntListener(PropHuntManager var1) {
      super(var1);
      this.a = var1;
   }

   @EventHandler
   public void a(ProjectileHitEvent var1) {
      if (var1.getEntity().getShooter() instanceof Player var2 && this.a(var2, PropHuntGamer.class) != null) {
         var1.getEntity().remove();
      }
   }

   @EventHandler
   public void a(EntityDamageEvent var1) {
      if (var1.getCause() != DamageCause.CUSTOM && this.a(var1.getEntity(), PropHuntGamer.class) != null) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent var1) {
      if (var1.getDamager() instanceof Projectile var2 && var2.getShooter() instanceof Player var3) {
         PropHuntGamer var9 = this.a(var3, PropHuntGamer.class);
         if (var9 == null || var9.f()) {
            return;
         }

         PropHuntGame var5 = var9.getGame();
         if (var9.r() != var5.r()) {
            var1.setCancelled(true);
            return;
         }

         PropHuntGamer var6 = this.a(var1.getEntity(), PropHuntGamer.class);
         if (var6 == null) {
            PropHuntProp var7 = var5.a(var1.getEntity().getLocation());
            if (var7 != null && var7.d() != null) {
               var6 = this.a(var7.d(), PropHuntGamer.class);
            }
         }

         if (var6 == null || var6.f()) {
            return;
         }

         var1.setCancelled(true);
         var9.a(var6, 2.0);
      }
   }

   @EventHandler
   public void b(EntityDamageByEntityEvent var1) {
      if (var1.getDamager() instanceof Player var2) {
         PropHuntGamer var7 = this.a(var2, PropHuntGamer.class);
         if (var7 == null || var7.f()) {
            return;
         }

         PropHuntGame var4 = var7.getGame();
         if (var7.r() == var4.q()) {
            var7.x();
         }

         if (var7.r() == var4.q() || var7.v() > 0) {
            var1.setCancelled(true);
            return;
         }

         PropHuntProp var5 = var4.b(var2.getEyeLocation());
         if (var5 == null || var5.d() == null) {
            var1.setCancelled(true);
            return;
         }

         PropHuntGamer var6 = (PropHuntGamer)var4.getGamers().c(var5.d());
         if (var6 == null) {
            return;
         }

         var1.setCancelled(true);
         var7.a(var6, 2.0);
      }
   }

   @EventHandler
   public void a(AsyncPacketEntityInteractEvent var1) {
      Bukkit.getScheduler().runTask(this.a.d().getPlugin(), () -> {
         Player var2 = var1.getPlayer();
         PropHuntGamer var3 = this.a(var2, PropHuntGamer.class);
         if (var3 != null && !var3.f()) {
            PropHuntGame var4 = var3.getGame();

            for (PropHuntInspectionMarker var6 : var3.m().values()) {
               if (var6.a().a().getEntityId() == var1.getId()) {
                  if (var1.isAttack()) {
                     PropHuntProp var7 = var4.b(var2.getEyeLocation());
                     if (var7 == null || var7.d() == null || var3.r() != var4.r()) {
                        return;
                     }

                     PropHuntGamer var8 = (PropHuntGamer)var4.getGamers().c(var7.d());
                     if (var8 != null) {
                        if (var8.u() > 0) {
                           var2.leaveVehicle();
                        }

                        var3.a(var8, 2.0);
                     }
                  } else {
                     var3.y();
                  }
                  break;
               }
            }

            return;
         }
      });
   }

   @EventHandler
   public void b(PlayerInteractAtEntityEvent var1) {
      Player var2 = var1.getPlayer();
      PropHuntGamer var3 = this.a(var2, PropHuntGamer.class);
      if (var3 != null && !var3.f() && var1.getHand() == EquipmentSlot.HAND) {
         var3.y();
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      PropHuntGamer var3 = this.a(var2, PropHuntGamer.class);
      if (var3 != null && !var3.f()) {
         if (var1.getHand() != EquipmentSlot.HAND) {
            var1.setCancelled(true);
         } else {
            if (System.currentTimeMillis() - var3.toUser().f() > 100L) {
               if (EngineUtils.a(var1.getAction())) {
                  var3.x();
               } else if (EngineUtils.b(var1.getAction())) {
                  var3.y();
               }

               var3.toUser().a(System.currentTimeMillis());
            }

            if (var1.getMaterial() != Material.BOW) {
               var1.setCancelled(true);
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      PropHuntGamer var4 = this.a(var3, PropHuntGamer.class);
      if (var4 != null && var2 != null && !Locations.a(var2, var1.getFrom())) {
         PropHuntGame var5 = var4.getGame();
         if (var4.f()) {
            if (!var5.getMap().f().a(var2)) {
               var3.setFlying(true);
               var4.a(var5.getMap().e());
            }
         } else if (var4.r() == var5.q()) {
            PropHuntProp var6 = var4.s();
            List var7 = (List)var5.x().get(var6.a());
            if (var7 == null) {
               return;
            }

            for (UUID var9 : new ArrayList<UUID>(var7)) {
               PropHuntGamer var10 = (PropHuntGamer)var5.getGamers().a(var9);
               if (var10 != null) {
                  PropHuntInspectionMarker var11 = (PropHuntInspectionMarker)var10.m().get(var6.a());
                  if (var11 != null) {
                     var10.a(var6.a(), var11);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void a(EntityDismountEvent var1) {
      PropHuntGamer var2 = this.a(var1.getEntity(), PropHuntGamer.class);
      if (var2 != null && !var2.f()) {
         PropHuntProp var3 = (PropHuntProp)var2.getGame().s().get(var1.getDismounted().getUniqueId());
         if (var3 != null) {
            var2.f(0);
            Player var4 = var2.toPlayer();
            var4.setExp(0.0F);
            var4.setLevel(0);
            var4.setAllowFlight(false);
            var4.getWorld().playEffect(var4.getLocation(), Effect.STEP_SOUND, var3.c().getType());
            var3.e().getBlock().setType(Material.AIR);
         }
      }
   }
}
