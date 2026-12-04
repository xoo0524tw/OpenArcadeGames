package ro.fr33styler.arcade.game.splegg.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.world.block.BlockFloodFill;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.SpleggManager;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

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
import org.bukkit.util.BlockIterator;

public class SpleggListener extends GameListener {
   private final SpleggManager a;

   public SpleggListener(SpleggManager var1) {
      super(var1);
      this.a = var1;
   }

   @EventHandler
   public void a(EntitySpawnEvent var1) {
      if (var1.getEntityType() == EntityType.CHICKEN) {
         for (SpleggGame var3 : this.a.getSessions().d().values()) {
            if (var3.getMap().g().a(var1.getLocation())) {
               var1.setCancelled(true);
               break;
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      if (this.a.d().k().a(var1) && EngineUtils.b(var1.getAction())) {
         Player var2 = var1.getPlayer();
         SpleggGamer var3 = this.a(var2, SpleggGamer.class);
         if (var3 != null && !var3.f() && var2.getInventory().getHeldItemSlot() == 0) {
            var3.e(var3.getGame().AAsBlockPartySettings().q());
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      SpleggGamer var4 = this.a(var3, SpleggGamer.class);
      if (var4 != null && var2 != null && !Locations.a(var1.getFrom(), var2)) {
         SpleggGame var5 = var4.getGame();
         if (!var5.getMap().g().a(var2)) {
            if (var4.f()) {
               var3.setFlying(true);
               var1.setTo(var5.getMap().f());
            } else {
               var4.r();
            }
         }
      }
   }

   @EventHandler
   public void a(ProjectileHitEvent var1) {
      Projectile var2 = var1.getEntity();
      if (var1.getEntityType() == EntityType.EGG && var2.getShooter() instanceof Player var3) {
         SpleggGamer var9 = this.a(var3, SpleggGamer.class);
         if (var9 == null || var9.f()) {
            return;
         }

         SpleggGame var5 = var9.getGame();
         BlockIterator var6 = new BlockIterator(var2.getWorld(), var2.getLocation().toVector(), var2.getVelocity().normalize(), 0.0, 4);
         Block var7 = null;

         while (var6.hasNext()) {
            var7 = var6.next();
            if (var7.getType() != Material.AIR) {
               break;
            }
         }

         if (var7 != null && var5.getMap().g().a(var7)) {
            var2.remove();
            Location var8 = var7.getLocation();
            if (var7.getType() == Material.TNT) {
               var3.getWorld().playEffect(var8, Effect.EXPLOSION_HUGE, 10);
               var3.getWorld().playSound(var8, LegacySounds.p, 1.0F, 1.0F);
               BlockFloodFill.a(4, var7, var2x -> {
                  var5.b().add(var2x.getState());
                  var2x.setType(Material.AIR);
                  var9.c(var9.m() + 1);
               });
            } else {
               var5.b().add(var7.getState());
               var7.setType(Material.AIR);
               var9.c(var9.m() + 1);
               if (var5.AAsBlockPartySettings().u()) {
                  var3.getWorld().playEffect(var8, Effect.MOBSPAWNER_FLAMES, 5);
               }

               if (var5.AAsBlockPartySettings().t()) {
                  var3.getWorld().playSound(var8, LegacySounds.av, 0.7F, 1.0F);
               }

               var3.getWorld().spigot().playEffect(var8, Effect.PARTICLE_SMOKE, 0, 0, 0.3F, 0.3F, 0.3F, 0.0F, 30, 5);
            }
         }
      }
   }
}
