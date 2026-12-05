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
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class QuakeListener extends GameListener {
   public QuakeListener(QuakeManager quakeManager) {
      super(quakeManager);
   }

   @EventHandler
   @Override
   public void a(PlayerToggleSneakEvent event) {
      QuakeGamer quakeGamer = this.a(event.getPlayer(), QuakeGamer.class);
      if (quakeGamer != null && !quakeGamer.f()) {
         if (event.isSneaking()) {
            event.getPlayer().sendMessage(quakeGamer.getGame().getMessages().getSneakingDisabled());
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      QuakeGamer quakeGamer = this.a(player, QuakeGamer.class);
      if (quakeGamer != null && location != null && !Locations.a(event.getFrom(), location)) {
         QuakeGame quakeGame = quakeGamer.getGame();
         if (quakeGamer.f()) {
            if (!quakeGame.getMap().getPlayZone().a(location)) {
               player.setFlying(true);
               quakeGamer.a(quakeGame.getMap().getSpectator());
            }
         } else {
            if (location.getBlock().getRelative(BlockFace.DOWN).isEmpty() && quakeGamer.q() == 0) {
               player.setAllowFlight(true);
            }

            if (location.getBlock().isLiquid() || !quakeGame.getMap().getPlayZone().a(location)) {
               event.setTo((Location)Randoms.a(quakeGame.getMap().getSpawns()));
               quakeGamer.d(quakeGamer.n() + 1);
               player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, quakeGame.getSettings().getInvincibility(), 1, false, false));
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleFlightEvent event) {
      Player player = event.getPlayer();
      QuakeGamer quakeGamer = this.a(player, QuakeGamer.class);
      if (quakeGamer != null && !quakeGamer.f()) {
         event.setCancelled(true);
         player.setAllowFlight(false);
         player.setFlying(false);
         QuakeGame quakeGame = quakeGamer.getGame();
         if (quakeGamer.q() > 0) {
            quakeGamer.a(quakeGame.getMessages().getDashCooldown());
         } else {
            quakeGamer.playSound(ArcadeSound.ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            player.setVelocity(player.getEyeLocation().getDirection().multiply(quakeGame.getSettings().getDashDistance()).setY(quakeGame.getSettings().getDashHeight()));
            quakeGamer.f(quakeGame.getSettings().getDashCooldown());
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      QuakeGamer quakeGamer = this.a(player, QuakeGamer.class);
      if (quakeGamer != null && !quakeGamer.f()) {
         QuakeGame quakeGame = quakeGamer.getGame();
         if (event.getAction() == Action.PHYSICAL) {
            Block block = event.getClickedBlock();
            if (block == null) {
               return;
            }

            block = block.getRelative(BlockFace.DOWN);
            if (block.getType() == Material.REDSTONE_BLOCK) {
               player.setVelocity(player.getEyeLocation().getDirection().multiply(2).setY(0.7));
               VersionAdapters.get().playSound(player, ArcadeSound.ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            } else if (block.getType() == Material.LAPIS_BLOCK) {
               player.setVelocity(player.getEyeLocation().getDirection().setY(1.5));
               VersionAdapters.get().playSound(player, ArcadeSound.ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            }
         } else if (VersionAdapters.get().isMainHandInteract(quakeGame.getEngine().getPlatform(), event)) {
            if (player.getInventory().getHeldItemSlot() != 0) {
               return;
            }

            if (EngineUtils.b(event.getAction())) {
               if (quakeGamer.o() == 0) {
                  Location location = player.getEyeLocation();
                  Vector vector = location.getDirection();
                  quakeGamer.playSound(ArcadeSound.BLAZE_HURT, 1.0F, 2.0F);
                  player.removePotionEffect(PotionEffectType.INVISIBILITY);

                  for (int index = 0; index < 50 && !quakeGame.getManager().getEngine().getPlatform().isInsideBlockHitbox(location); index++) {
                     VersionAdapters.get().spawnParticle(player.getWorld(), ArcadeParticle.FIREWORKS_SPARK, location, 1, 0.0, 0.0, 0.0, 0.0);
                     double doubleVal = 0.0;
                     QuakeGamer quakeGamer2 = null;

                     for (QuakeGamer quakeGamer3 : quakeGame.getGamers()) {
                        if (quakeGamer3 != quakeGamer && !quakeGamer3.f()) {
                           Player player2 = quakeGamer3.toPlayer();
                           if (!player2.hasPotionEffect(PotionEffectType.INVISIBILITY) && player2.getWorld() == player.getWorld()) {
                              double doubleVal2 = player2.getEyeHeight() / 2.0;
                              Location location2 = player2.getLocation().add(0.0, doubleVal2, 0.0);
                              double doubleVal3 = location.distanceSquared(location2);
                              if (doubleVal3 < quakeGame.getSettings().getHitboxSize() && (quakeGamer2 == null || doubleVal > doubleVal3)) {
                                 doubleVal = doubleVal3;
                                 quakeGamer2 = quakeGamer3;
                              }
                           }
                        }
                     }

                     if (quakeGamer2 != null) {
                        VersionAdapters.get().playSound(player.getWorld(), location, ArcadeSound.BLAZE_DEATH, 1.0F, 2.0F);
                        Context context = Contexts.a(quakeGamer2, text -> text.equals("killer") ? quakeGamer.getName() : null);
                        quakeGame.getGamers().a(quakeGame.getMessages().getPlayerGibbed(), context);
                        Fireworks.a(quakeGame.getEngine().getPlatform(), location, quakeGame.getSettings().getExplodeColor());
                        quakeGamer2.a((Location)Randoms.a(quakeGame.getMap().getSpawns()));
                        quakeGamer2.d(quakeGamer2.n() + 1);
                        quakeGamer.c(quakeGamer.m() + 1);
                        quakeGamer2.toPlayer().addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.INVISIBILITY, quakeGame.getSettings().getInvincibility(), 1, false, false, true));
                        if (quakeGamer.m() >= quakeGame.getSettings().getKillsToWin()) {
                           quakeGame.w();
                        }
                        break;
                     }

                     location.add(vector);
                  }

                  quakeGamer.e(quakeGame.getSettings().getShotCooldown());
               }
            } else if (EngineUtils.a(event.getAction())) {
               if (quakeGamer.q() > 0) {
                  quakeGamer.a(quakeGame.getMessages().getDashCooldown());
               } else {
                  quakeGamer.playSound(ArcadeSound.ENDER_DRAGON_FLAP, 1.0F, 1.0F);
                  player.setVelocity(player.getEyeLocation().getDirection().multiply(quakeGame.getSettings().getDashDistance()).setY(quakeGame.getSettings().getDashHeight()));
                  quakeGamer.f(quakeGame.getSettings().getDashCooldown());
               }
            }
         }
      }
   }
}
