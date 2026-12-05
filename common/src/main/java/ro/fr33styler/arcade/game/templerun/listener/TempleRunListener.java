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
   private final TempleRunManager templeRunManager;

   public TempleRunListener(TempleRunManager manager22) {
      super(manager22);
      this.templeRunManager = manager22;
      VersionAdapters.get().registerItemPickupListener(manager22.getEngine().getPlugin(), this::onItemPickup);
   }

   @EventHandler
   public void onItemMerge(ItemMergeEvent event) {
      for (TempleRunGame templeRunGame : this.templeRunManager.getSessions().getGames().values()) {
         Item item = event.getEntity();
         if (templeRunGame.getMap().getPlayZone().contains(item.getLocation()) && templeRunGame.getSpawnedItems().containsKey(item.getUniqueId())) {
            event.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void onItemDespawn(ItemDespawnEvent event) {
      for (TempleRunGame templeRunGame : this.templeRunManager.getSessions().getGames().values()) {
         Item item = event.getEntity();
         if (templeRunGame.getMap().getPlayZone().contains(item.getLocation()) && templeRunGame.getSpawnedItems().containsKey(item.getUniqueId())) {
            event.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      Location location = event.getTo();
      TempleRunGamer templeRunGamer = this.getActiveGamer(player, TempleRunGamer.class);
      if (templeRunGamer != null && location != null && !Locations.isSameBlock(event.getFrom(), location)) {
         TempleRunGame templeRunGame = templeRunGamer.getGame();
         if (templeRunGamer.isSpectator()) {
            if (!templeRunGame.getMap().getPlayZone().contains(location)) {
               player.setFlying(true);
               templeRunGamer.teleport(templeRunGame.getMap().getSpectator());
            }
         } else {
            Location location2 = templeRunGame.getMap().getFinishZone().getMin();
            templeRunGamer.setProgressPercent(location.distanceSquared(templeRunGame.getMap().getSpawn()) / templeRunGame.getMap().getSpawn().distanceSquared(location2) * 100.0);
            if (!templeRunGame.getMap().getPlayZone().contains(location) || location.getBlock().isLiquid()) {
               event.setTo(templeRunGamer.getCheckpoint());
               if (!templeRunGamer.isFinished()) {
                  templeRunGamer.setAttempts(templeRunGamer.getAttempts() + 1);
                  templeRunGamer.playSound(ArcadeSound.NOTE_BASS, 1.0F, 1.0F);
                  templeRunGamer.setCoinsCollected(templeRunGamer.getCoinsCollected() - templeRunGamer.getCheckpointCoins());
                  templeRunGamer.getCollectedItems().removeAll(templeRunGamer.getCheckpointCollectedItems());
                  templeRunGamer.getCheckpointCollectedItems().clear();
                  templeRunGamer.setCheckpointCoins(0);
                  templeRunGamer.setPowerup((ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup)null);
               }
            } else if (!templeRunGamer.isFinished() && templeRunGame.getMap().getFinishZone().contains(location)) {
               Fireworks.detonateRandom(templeRunGame.getEngine().getPlatform(), templeRunGamer.toPlayer().getEyeLocation());
               templeRunGamer.setFinished(true);
               templeRunGamer.setSpectator(true);
               templeRunGame.getSpectatorTeam().addEntry(templeRunGamer.getName());
               templeRunGamer.setCheckpoint(location);
               templeRunGamer.setCheckpointCoins(0);
               templeRunGamer.getCollectedItems().clear();
               templeRunGamer.setProgressPercent(100.0);
               templeRunGamer.getCheckpointCollectedItems().clear();
               templeRunGame.getPlayingTeam().removeEntry(player.getName());
               templeRunGame.getFinishedTeam().addEntry(player.getName());
               String text = Strings.formatDuration(templeRunGame.getSettings().getTimeDuration() - templeRunGame.getTimeLeft());
               Context context = Contexts.withVariables(templeRunGamer, text2 -> text2.equals("time") ? text : null);

               for (TempleRunGamer templeRunGamer2 : templeRunGame.getGamers()) {
                  if (!templeRunGamer2.isFinished() && !templeRunGamer2.isSpectator()) {
                     templeRunGamer2.setRank(templeRunGamer2.getRank() + 1);
                  }

                  templeRunGamer2.sendMessage(templeRunGame.getMessages().getPlayerFinished(), context);
               }

               templeRunGame.checkEndCondition();
            }
         }
      }
   }

   private boolean onItemPickup(Player picker, Item item) {
      TempleRunGamer templeRunGamer = this.getActiveGamer(picker, TempleRunGamer.class);
      if (templeRunGamer != null && !templeRunGamer.isSpectator()) {
         TempleRunGame templeRunGame = templeRunGamer.getGame();
         if (templeRunGame.getSpawnedItems().containsKey(item.getUniqueId())) {
            if (!templeRunGamer.isFinished() && templeRunGamer.getCollectedItems().add(item.getUniqueId())) {
               Player player = templeRunGamer.toPlayer();
               templeRunGamer.getCheckpointCollectedItems().add(item.getUniqueId());
               if (templeRunGamer.getCheckpointCollectedItems().size() >= templeRunGame.getSettings().getCheckpointAt()) {
                  templeRunGamer.setCheckpointCoins(0);
                  templeRunGamer.getCheckpointCollectedItems().clear();
                  templeRunGamer.setCheckpoint(player.getLocation());
                  templeRunGamer.sendMessage(templeRunGame.getMessages().getCheckpointreached());
               }

               ItemStack item2 = item.getItemStack();
               if (item2.getType() == Material.GOLD_NUGGET) {
                  if (templeRunGamer.getTempleRunPowerup() instanceof TempleRunCoinBooster) {
                     templeRunGamer.setCoinsCollected(templeRunGamer.getCoinsCollected() + 2);
                     templeRunGamer.setCheckpointCoins(templeRunGamer.getCheckpointCoins() + 2);
                  } else {
                     templeRunGamer.setCoinsCollected(templeRunGamer.getCoinsCollected() + 1);
                     templeRunGamer.setCheckpointCoins(templeRunGamer.getCheckpointCoins() + 1);
                  }

                  templeRunGamer.playSound(ArcadeSound.ARROW_HIT_PLAYER, 0.7F, 1.0F);
               } else if (templeRunGamer.getTempleRunPowerup() == null && VersionAdapters.get().isColoredItemStack(item2, ColoredBlockType.WOOL, ArcadeColor.RED)) {
                  templeRunGamer.setPowerup(new TempleRunCoinBooster(templeRunGame.getSettings().getCoinBoosterDuration()));
               }
            }
            return true;
         }
      }
      return false;
   }
}
