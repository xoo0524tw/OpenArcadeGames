package ro.fr33styler.arcade.game.templerun.listener;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunCoinBooster;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.ItemDespawnEvent;
import org.bukkit.event.entity.ItemMergeEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.api.engine.text.Context;

public class TempleRunListener extends GameListener {
   private final TempleRunManager a;

   public TempleRunListener(TempleRunManager var1) {
      super(var1);
      this.a = var1;
   }

   @EventHandler
   public void a(ItemMergeEvent var1) {
      for (TempleRunGame var3 : this.a.getSessions().d().values()) {
         Item var4 = var1.getEntity();
         if (var3.getMap().g().a(var4.getLocation()) && var3.w().containsKey(var4.getUniqueId())) {
            var1.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void a(ItemDespawnEvent var1) {
      for (TempleRunGame var3 : this.a.getSessions().d().values()) {
         Item var4 = var1.getEntity();
         if (var3.getMap().g().a(var4.getLocation()) && var3.w().containsKey(var4.getUniqueId())) {
            var1.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Player var2 = var1.getPlayer();
      Location var3 = var1.getTo();
      TempleRunGamer var4 = this.a(var2, TempleRunGamer.class);
      if (var4 != null && var3 != null && !Locations.a(var1.getFrom(), var3)) {
         TempleRunGame var5 = var4.getGame();
         if (var4.f()) {
            if (!var5.getMap().g().a(var3)) {
               var2.setFlying(true);
               var4.a(var5.getMap().f());
            }
         } else {
            Location var6 = var5.getMap().h().b();
            var4.a(var3.distanceSquared(var5.getMap().e()) / var5.getMap().e().distanceSquared(var6) * 100.0);
            if (!var5.getMap().g().a(var3) || var3.getBlock().isLiquid()) {
               var1.setTo(var4.r());
               if (!var4.s()) {
                  var4.f(var4.q() + 1);
                  var4.a(LegacySounds.F, 1.0F, 1.0F);
                  var4.d(var4.n() - var4.o());
                  var4.u().removeAll(var4.v());
                  var4.v().clear();
                  var4.e(0);
                  var4.a((ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup)null);
               }
            } else if (!var4.s() && var5.getMap().h().a(var3)) {
               Fireworks.a(var5.j().k(), var4.toPlayer().getEyeLocation());
               var4.c(true);
               var4.b(true);
               var5.i().a(var4.p());
               var4.b(var3);
               var4.e(0);
               var4.u().clear();
               var4.a(100.0);
               var4.v().clear();
               var5.p().b(var2.getName());
               var5.q().a(var2.getName());
               String var7 = Strings.a(var5.AAsBlockPartySettings().r() - var5.x());
               Context var8 = Contexts.a(var4, var1x -> var1x.equals("time") ? var7 : null);

               for (TempleRunGamer var10 : var5.getGamers()) {
                  if (!var10.s() && !var10.f()) {
                     var10.c(var10.m() + 1);
                  }

                  var10.a(var5.e().ah(), var8);
               }

               var5.y();
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerPickupItemEvent var1) {
      TempleRunGamer var2 = this.a(var1.getPlayer(), TempleRunGamer.class);
      if (var2 != null && !var2.f()) {
         Item var3 = var1.getItem();
         TempleRunGame var4 = var2.getGame();
         if (var4.w().containsKey(var3.getUniqueId())) {
            var1.setCancelled(true);
            if (!var2.s() && var2.u().add(var3.getUniqueId())) {
               Player var5 = var2.toPlayer();
               var2.v().add(var3.getUniqueId());
               if (var2.v().size() >= var4.AAsBlockPartySettings().p()) {
                  var2.e(0);
                  var2.v().clear();
                  var2.b(var5.getLocation());
                  var2.sendMessage(var4.e().aj());
               }

               ItemStack var6 = var3.getItemStack();
               if (var6.getType() == Material.GOLD_NUGGET) {
                  if (var2.t() instanceof TempleRunCoinBooster) {
                     var2.d(var2.n() + 2);
                     var2.e(var2.o() + 2);
                  } else {
                     var2.d(var2.n() + 1);
                     var2.e(var2.o() + 1);
                  }

                  var2.a(LegacySounds.cj, 0.7F, 1.0F);
               } else if (var2.t() == null && var6.getType() == Material.WOOL && var6.getData().getData() == 14) {
                  var2.a(new TempleRunCoinBooster(var4.AAsBlockPartySettings().q()));
               }
            }
         }
      }
   }
}
