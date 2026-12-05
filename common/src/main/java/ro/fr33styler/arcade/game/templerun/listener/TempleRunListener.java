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
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.ItemDespawnEvent;
import org.bukkit.event.entity.ItemMergeEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class TempleRunListener extends GameListener {
   private final TempleRunManager manager2;

   public TempleRunListener(TempleRunManager manager22) {
      super(manager22);
      this.manager2 = manager22;
      VersionAdapters.get().registerItemPickupListener(manager22.getEngine().getPlugin(), this::onItemPickup);
   }

   @EventHandler
   public void a(ItemMergeEvent event) {
      for (TempleRunGame templeRunGame : this.manager2.getSessions().d().values()) {
         Item item = event.getEntity();
         if (templeRunGame.getMap().getPlayZone().a(item.getLocation()) && templeRunGame.w().containsKey(item.getUniqueId())) {
            event.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void a(ItemDespawnEvent event) {
      for (TempleRunGame templeRunGame : this.manager2.getSessions().d().values()) {
         Item item = event.getEntity();
         if (templeRunGame.getMap().getPlayZone().a(item.getLocation()) && templeRunGame.w().containsKey(item.getUniqueId())) {
            event.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      Location location = event.getTo();
      TempleRunGamer templeRunGamer = this.a(player, TempleRunGamer.class);
      if (templeRunGamer != null && location != null && !Locations.a(event.getFrom(), location)) {
         TempleRunGame templeRunGame = templeRunGamer.getGame();
         if (templeRunGamer.f()) {
            if (!templeRunGame.getMap().getPlayZone().a(location)) {
               player.setFlying(true);
               templeRunGamer.a(templeRunGame.getMap().getSpectator());
            }
         } else {
            Location location2 = templeRunGame.getMap().getFinishZone().b();
            templeRunGamer.a(location.distanceSquared(templeRunGame.getMap().getSpawn()) / templeRunGame.getMap().getSpawn().distanceSquared(location2) * 100.0);
            if (!templeRunGame.getMap().getPlayZone().a(location) || location.getBlock().isLiquid()) {
               event.setTo(templeRunGamer.getLocation7());
               if (!templeRunGamer.s()) {
                  templeRunGamer.f(templeRunGamer.q() + 1);
                  templeRunGamer.playSound(ArcadeSound.NOTE_BASS, 1.0F, 1.0F);
                  templeRunGamer.d(templeRunGamer.n() - templeRunGamer.o());
                  templeRunGamer.u().removeAll(templeRunGamer.v());
                  templeRunGamer.v().clear();
                  templeRunGamer.e(0);
                  templeRunGamer.a((ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup)null);
               }
            } else if (!templeRunGamer.s() && templeRunGame.getMap().getFinishZone().a(location)) {
               Fireworks.a(templeRunGame.getEngine().getPlatform(), templeRunGamer.toPlayer().getEyeLocation());
               templeRunGamer.c(true);
               templeRunGamer.b(true);
               templeRunGame.getSpectatorTeam().addEntry(templeRunGamer.getName());
               templeRunGamer.setLocation7(location);
               templeRunGamer.e(0);
               templeRunGamer.u().clear();
               templeRunGamer.a(100.0);
               templeRunGamer.v().clear();
               templeRunGame.getScoreboardTeam5().removeEntry(player.getName());
               templeRunGame.getScoreboardTeam2().addEntry(player.getName());
               String text = Strings.a(templeRunGame.getSettings().getTimeDuration() - templeRunGame.x());
               Context context = Contexts.a(templeRunGamer, text2 -> text2.equals("time") ? text : null);

               for (TempleRunGamer templeRunGamer2 : templeRunGame.getGamers()) {
                  if (!templeRunGamer2.s() && !templeRunGamer2.f()) {
                     templeRunGamer2.c(templeRunGamer2.m() + 1);
                  }

                  templeRunGamer2.sendMessage(templeRunGame.getMessages().getPlayerFinished(), context);
               }

               templeRunGame.y();
            }
         }
      }
   }

   private boolean onItemPickup(Player picker, Item item) {
      TempleRunGamer templeRunGamer = this.a(picker, TempleRunGamer.class);
      if (templeRunGamer != null && !templeRunGamer.f()) {
         TempleRunGame templeRunGame = templeRunGamer.getGame();
         if (templeRunGame.w().containsKey(item.getUniqueId())) {
            if (!templeRunGamer.s() && templeRunGamer.u().add(item.getUniqueId())) {
               Player player = templeRunGamer.toPlayer();
               templeRunGamer.v().add(item.getUniqueId());
               if (templeRunGamer.v().size() >= templeRunGame.getSettings().getCheckpointAt()) {
                  templeRunGamer.e(0);
                  templeRunGamer.v().clear();
                  templeRunGamer.setLocation7(player.getLocation());
                  templeRunGamer.sendMessage(templeRunGame.getMessages().getCheckpointreached());
               }

               ItemStack item2 = item.getItemStack();
               if (item2.getType() == Material.GOLD_NUGGET) {
                  if (templeRunGamer.getTempleRunPowerup() instanceof TempleRunCoinBooster) {
                     templeRunGamer.d(templeRunGamer.n() + 2);
                     templeRunGamer.e(templeRunGamer.o() + 2);
                  } else {
                     templeRunGamer.d(templeRunGamer.n() + 1);
                     templeRunGamer.e(templeRunGamer.o() + 1);
                  }

                  templeRunGamer.playSound(ArcadeSound.ARROW_HIT_PLAYER, 0.7F, 1.0F);
               } else if (templeRunGamer.getTempleRunPowerup() == null && VersionAdapters.get().isColoredItemStack(item2, ColoredBlockType.WOOL, ArcadeColor.RED)) {
                  templeRunGamer.a(new TempleRunCoinBooster(templeRunGame.getSettings().getCoinBoosterDuration()));
               }
            }
            return true;
         }
      }
      return false;
   }
}
