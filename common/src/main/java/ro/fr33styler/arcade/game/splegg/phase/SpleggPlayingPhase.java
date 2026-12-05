package ro.fr33styler.arcade.game.splegg.phase;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;

import java.util.Collections;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class SpleggPlayingPhase implements Phase {
   private final SpleggGame game;

   public SpleggPlayingPhase(SpleggGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.setTimeLeft(this.game.getSettings().getTimeDuration());
      this.game.setGamers((SpleggGamer[])this.game.getGamers().toArray(new SpleggGamer[this.game.getGamers().size()]));
      int index = 0;
      List list = this.game.getMap().getSpawn();
      Collections.shuffle(list);

      for (SpleggGamer spleggGamer : this.game.getGamers()) {
         spleggGamer.teleport((Location)list.get(index++ % list.size()));
         spleggGamer.toPlayer().getInventory().setItem(0, new ItemBuilder(ArcadeMaterial.IRON_SHOVEL).setDisplayName(this.game.getMessages().getEggLauncher()).build());
      }
   }

   public void stop() {
      this.game.getActiveEggs().values().forEach(Entity::remove);
      this.game.getActiveEggs().clear();
      this.game.setGamers((ro.fr33styler.arcade.game.splegg.player.SpleggGamer[])null);
      this.game.getMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
      this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.game.getManager().getMessages().getGamePhasePlaying();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.game.getTimeLeft() > 0) {
            this.game.setTimeLeft(this.game.getTimeLeft() - 1);
            this.game.getGamers().updateSidebars(this.game.getMessages().getSidebarPlaying());
         } else {
            this.game.finishGame();
         }
      }

      for (SpleggGamer spleggGamer : this.game.getGamers()) {
         if (!spleggGamer.isSpectator() && longVal % this.game.getSettings().getShootDelay() == 0L && spleggGamer.getEggBurstRemaining() > 0) {
            Player player = spleggGamer.toPlayer();
            Location location = player.getEyeLocation();
            spleggGamer.playSound(ArcadeSound.GHAST_SHOOT, 0.4F, 2.0F);
            spleggGamer.setEggBurstRemaining(spleggGamer.getEggBurstRemaining() - 1);
            spleggGamer.setEggsFired(spleggGamer.getEggsFired() + 1);
            Vector vector = location.getDirection();
            Location spawnLoc = VersionAdapters.get().isSpleggEggSpawnOffset() ? location.add(vector) : location;
            Egg egg = player.getWorld().spawn(spawnLoc, Egg.class);
            egg.setShooter(player);
            egg.setVelocity(vector.multiply(this.game.getSettings().getEggSpeed()));
            this.game.getActiveEggs().put(egg.getUniqueId(), egg);
         }
      }
   }
}
