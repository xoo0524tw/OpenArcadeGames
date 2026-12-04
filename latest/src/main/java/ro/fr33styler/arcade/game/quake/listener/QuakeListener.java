package ro.fr33styler.arcade.game.quake.listener;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.QuakeManager;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;
import ro.fr33styler.arcade.support.random.Randoms;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;

public class QuakeListener extends GameListener {
   public QuakeListener(QuakeManager var1) {
      super(var1);
   }

   @EventHandler
   @Override
   public void a(PlayerToggleSneakEvent var1) {
      QuakeGamer var2 = this.a(var1.getPlayer(), QuakeGamer.class);
      if (var2 != null && !var2.f()) {
         if (var1.isSneaking()) {
            var1.getPlayer().sendMessage(var2.getGame().e().am());
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      QuakeGamer var4 = this.a(var3, QuakeGamer.class);
      if (var4 != null && var2 != null && !Locations.a(var1.getFrom(), var2)) {
         QuakeGame var5 = var4.getGame();
         if (var4.f()) {
            if (!var5.getMap().g().a(var2)) {
               var3.setFlying(true);
               var4.a(var5.getMap().f());
            }
         } else {
            if (var2.getBlock().getRelative(BlockFace.DOWN).isEmpty() && var4.q() == 0) {
               var3.setAllowFlight(true);
            }

            if (var2.getBlock().isLiquid() || !var5.getMap().g().a(var2)) {
               var1.setTo((Location)Randoms.a(var5.getMap().e()));
               var4.d(var4.n() + 1);
               var3.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, var5.AAsBlockPartySettings().o(), 1, false, false));
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleFlightEvent var1) {
      Player var2 = var1.getPlayer();
      QuakeGamer var3 = this.a(var2, QuakeGamer.class);
      if (var3 != null && !var3.f()) {
         var1.setCancelled(true);
         var2.setAllowFlight(false);
         var2.setFlying(false);
         QuakeGame var4 = var3.getGame();
         if (var3.q() > 0) {
            var3.a(var4.e().an());
         } else {
            var3.a(Sound.ENTITY_ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            var2.setVelocity(var2.getEyeLocation().getDirection().multiply(var4.AAsBlockPartySettings().r()).setY(var4.AAsBlockPartySettings().s()));
            var3.f(var4.AAsBlockPartySettings().q());
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      QuakeGamer var3 = this.a(var2, QuakeGamer.class);
      if (var3 != null && !var3.f()) {
         QuakeGame var4 = var3.getGame();
         if (var1.getAction() == Action.PHYSICAL) {
            Block var5 = var1.getClickedBlock();
            if (var5 == null) {
               return;
            }

            var5 = var5.getRelative(BlockFace.DOWN);
            if (var5.getType() == Material.REDSTONE_BLOCK) {
               var2.setVelocity(var2.getEyeLocation().getDirection().multiply(2).setY(0.7));
               var2.playSound(var2.getLocation(), Sound.ENTITY_ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            } else if (var5.getType() == Material.LAPIS_BLOCK) {
               var2.setVelocity(var2.getEyeLocation().getDirection().setY(1.5));
               var2.playSound(var2.getLocation(), Sound.ENTITY_ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            }
         } else if (var1.getHand() == EquipmentSlot.HAND) {
            if (var2.getInventory().getHeldItemSlot() != 0) {
               return;
            }

            if (EngineUtils.b(var1.getAction())) {
               if (var3.o() == 0) {
                  Location var20 = var2.getEyeLocation();
                  Vector var6 = var20.getDirection();
                  var3.a(Sound.ENTITY_BLAZE_HURT, 1.0F, 2.0F);
                  var2.removePotionEffect(PotionEffectType.INVISIBILITY);

                  for (int var7 = 0; var7 < 50 && !var4.getManager().d().k().b(var20); var7++) {
                     var2.getWorld().spawnParticle(Particle.FIREWORKS_SPARK, var20, 1, 0.0, 0.0, 0.0, 0.0);
                     double var8 = 0.0;
                     QuakeGamer var10 = null;

                     for (QuakeGamer var12 : var4.getGamers()) {
                        if (var12 != var3 && !var12.f()) {
                           Player var13 = var12.toPlayer();
                           if (!var13.hasPotionEffect(PotionEffectType.INVISIBILITY) && var13.getWorld() == var2.getWorld()) {
                              double var14 = var13.getEyeHeight() / 2.0;
                              Location var16 = var13.getLocation().add(0.0, var14, 0.0);
                              double var17 = var20.distanceSquared(var16);
                              if (var17 < var4.AAsBlockPartySettings().u() && (var10 == null || var8 > var17)) {
                                 var8 = var17;
                                 var10 = var12;
                              }
                           }
                        }
                     }

                     if (var10 != null) {
                        var2.getWorld().playSound(var20, Sound.ENTITY_BLAZE_DEATH, 1.0F, 2.0F);
                        Context var21 = Contexts.a(var10, var1x -> var1x.equals("killer") ? var3.p() : null);
                        var4.getGamers().a(var4.e().al(), var21);
                        Fireworks.a(var20, var4.AAsBlockPartySettings().y());
                        var10.a((Location)Randoms.a(var4.getMap().e()));
                        var10.d(var10.n() + 1);
                        var3.c(var3.m() + 1);
                        var10.toPlayer().addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, var4.AAsBlockPartySettings().o(), 1, false, false));
                        if (var3.m() >= var4.AAsBlockPartySettings().t()) {
                           var4.w();
                        }
                        break;
                     }

                     var20.add(var6);
                  }

                  var3.e(var4.AAsBlockPartySettings().p());
               }
            } else if (EngineUtils.a(var1.getAction())) {
               if (var3.q() > 0) {
                  var3.a(var4.e().an());
               } else {
                  var3.a(Sound.ENTITY_ENDER_DRAGON_FLAP, 1.0F, 1.0F);
                  var2.setVelocity(var2.getEyeLocation().getDirection().multiply(var4.AAsBlockPartySettings().r()).setY(var4.AAsBlockPartySettings().s()));
                  var3.f(var4.AAsBlockPartySettings().q());
               }
            }
         }
      }
   }
}
