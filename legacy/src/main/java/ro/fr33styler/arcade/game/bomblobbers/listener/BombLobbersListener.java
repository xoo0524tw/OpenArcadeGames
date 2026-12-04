package ro.fr33styler.arcade.game.bomblobbers.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.block.physics.BlockPhysics;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersManager;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

import org.bukkit.Effect;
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

public class BombLobbersListener extends GameListener {
   private final BombLobbersManager a;

   public BombLobbersListener(BombLobbersManager var1) {
      super(var1);
      this.a = var1;
   }

   @EventHandler
   public void a(EntityDamageEvent var1) {
      if (this.a(var1.getEntity(), BombLobbersGamer.class) != null && var1.getCause() != DamageCause.CUSTOM) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void a(PlayerToggleFlightEvent var1) {
      Player var2 = var1.getPlayer();
      BombLobbersGamer var3 = this.a(var2, BombLobbersGamer.class);
      if (var3 != null && !var3.f()) {
         var1.setCancelled(true);
         var2.setAllowFlight(false);
         var2.setFlying(false);
         ItemStack var4 = var2.getInventory().getItem(0);
         if (var4 != null && var4.getAmount() > 0) {
            BombLobbersGame var5 = var3.getGame();
            var4.setAmount(var4.getAmount() - 1);
            var2.getInventory().setItem(0, var4.getAmount() == 0 ? null : var4);
            var3.d(var5.AAsBlockPartySettings().p());
            var2.getWorld().playEffect(var2.getLocation(), Effect.EXPLOSION_HUGE, 5);
            var2.playSound(var2.getLocation(), LegacySounds.p, 1.0F, 1.0F);
            var2.setVelocity(var2.getLocation().getDirection().multiply(var5.AAsBlockPartySettings().t()).setY(var5.AAsBlockPartySettings().u()));
         }
      }
   }

   @EventHandler
   public void a(ExplosionPrimeEvent var1) {
      if (var1.getEntityType() == EntityType.PRIMED_TNT) {
         TNTPrimed var2 = (TNTPrimed)var1.getEntity();
         BombLobbersGamer var3 = this.a(var2.getSource(), BombLobbersGamer.class);
         if (var3 == null) {
            return;
         }

         var1.setRadius(var3.getGame().AAsBlockPartySettings().r());
      }
   }

   @EventHandler
   public void a(EntityExplodeEvent var1) {
      if (var1.getEntityType() == EntityType.PRIMED_TNT) {
         TNTPrimed var2 = (TNTPrimed)var1.getEntity();
         BombLobbersGamer var3 = this.a(var2.getSource(), BombLobbersGamer.class);
         if (var3 == null) {
            return;
         }

         BombLobbersGame var4 = var3.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getPlaying()) {
            var1.setCancelled(true);
         } else if (var4.r().remove(var2.getUniqueId()) != null) {
            if (var3.n().d().a().a(var1.getLocation())) {
               var1.setCancelled(true);
            } else {
               for (BombLobbersGamer var6 : var4.getGamers()) {
                  if (var6.n() != var3.n() && !var6.g()) {
                     Player var7 = var6.toPlayer();
                     if (var2.getWorld() == var7.getWorld()) {
                        double var8 = var2.getLocation().distanceSquared(var7.getLocation());
                        if (!(var8 > 16.0)) {
                           if (var6.toPlayer().getHealth() <= 16.0 - var8) {
                              var7.damage(0.0);
                              var6.b(true);
                              var4.i().a(var6.p());
                              var6.a(var4.getMap().e());
                              var3.c(var3.m() + 1);
                              var3.a(LegacySounds.cj, 1.0F, 1.0F);
                              Context var10 = Contexts.a(var6, var1x -> var1x.equals("killer") ? var3.p() : null);
                              var4.getGamers().a(var4.e().ap(), var10);
                           } else {
                              var6.toPlayer().damage(16.0 - var8);
                           }
                        }
                     }
                  }
               }

               var1.blockList().forEach(var1x -> {
                  if (!var1x.isEmpty()) {
                     BlockPhysics.a(var1x, var1xx -> {
                        var4.b().add(var1xx.getState());
                        var1xx.setType(Material.AIR);
                     });
                  }
               });
               var1.blockList().clear();
               var4.x();
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      if (var2 != null && !Locations.a(var2, var1.getFrom())) {
         Player var3 = var1.getPlayer();
         BombLobbersGamer var4 = this.a(var3, BombLobbersGamer.class);
         if (var4 == null) {
            return;
         }

         BombLobbersGame var5 = var4.getGame();
         if (var4.f()) {
            if (!var5.getMap().f().a(var2)) {
               var1.setTo(var5.getMap().e());
               var3.setFlying(true);
            }
         } else if (var4.n().d().a().a(var2)) {
            if (var3.getInventory().getItem(0) != null && var2.getBlock().getRelative(BlockFace.DOWN).isEmpty()) {
               var3.setAllowFlight(true);
            }
         } else {
            var4.b(true);
            var5.i().a(var4.p());
            var1.setTo(var5.getMap().e());
            var5.getGamers().a(var5.e().aq(), var4);
            var5.x();
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      if (this.a.d().k().a(var1) && EngineUtils.b(var1.getAction())) {
         BombLobbersGamer var3 = this.a(var2, BombLobbersGamer.class);
         if (var3 == null || var3.f()) {
            return;
         }

         BombLobbersGame var4 = var3.getGame();
         if (var2.getInventory().getHeldItemSlot() == 0) {
            ItemStack var5 = var2.getInventory().getItem(0);
            if (var5 != null && var5.getAmount() > 0) {
               var5.setAmount(var5.getAmount() - 1);
               var2.getInventory().setItem(0, var5.getAmount() == 0 ? null : var5);
               var3.d(var4.AAsBlockPartySettings().p());
               Vector var6 = var2.getEyeLocation().getDirection().multiply(var4.AAsBlockPartySettings().s());
               TNTPrimed var7 = var4.getManager().BAsBombLobbersTntFactory().a(var2, var3.n().b().b(), var6);
               var7.setFuseTicks(60);
               var4.r().put(var7.getUniqueId(), var7);
            }
         }
      }
   }
}
