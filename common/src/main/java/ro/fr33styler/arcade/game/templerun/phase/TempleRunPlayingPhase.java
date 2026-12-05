package ro.fr33styler.arcade.game.templerun.phase;

import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunBooster;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup;
import ro.fr33styler.arcade.support.random.Randoms;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class TempleRunPlayingPhase implements Phase {
   private final TempleRunGame game;

   public TempleRunPlayingPhase(TempleRunGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.a(this.game.getSettings().getTimeDuration());
      this.game.setGamers((TempleRunGamer[])this.game.getGamers().a(new TempleRunGamer[this.game.getGamers().size()]));

      for (TempleRunGamer templeRunGamer : this.game.getGamers()) {
         templeRunGamer.setLocation7(this.game.getMap().getSpawn());
         templeRunGamer.a(this.game.getMap().getSpawn());
         this.game.getScoreboardTeam5().addEntry(templeRunGamer.getName());
         templeRunGamer.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
      }

      this.game.getMap().getPlayZone().b(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
      int index = Randoms.a().nextInt(10, 20);

      for (Location location : this.game.getMap().getCoinLocations()) {
         ItemStack item = new ItemStack(Material.GOLD_NUGGET);
         if (index > 0) {
            index--;
         } else {
            index = Randoms.a().nextInt(10, 20);
            item = VersionAdapters.get().createColoredItemStack(ColoredBlockType.WOOL, ((TempleRunBooster)Randoms.a(TempleRunBooster.values())).getColor(), 1);
         }

         Item item2 = location.getWorld().dropItem(location, item);
         item2.setVelocity(new Vector(0, 0, 0));
         this.game.w().put(item2.getUniqueId(), item2);
      }
   }

   public void stop() {
      this.game.w().values().forEach(Entity::remove);
      this.game.w().clear();
      this.game.getScoreboardTeam5().clearEntries();
      this.game.getScoreboardTeam2().clearEntries();
      this.game.setGamers((ro.fr33styler.arcade.game.templerun.player.TempleRunGamer[])null);
      this.game.getMap().getPlayZone().b(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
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
         if (this.game.x() > 0) {
            this.game.a(this.game.x() - 1);
            this.game.z();

            for (TempleRunGamer templeRunGamer : this.game.getGamers()) {
               TempleRunPowerup templeRunPowerup = templeRunGamer.getTempleRunPowerup();
               if (templeRunPowerup != null) {
                  if (templeRunPowerup.b() > 0) {
                     templeRunPowerup.a(templeRunPowerup.b() - 1);
                  } else {
                     templeRunGamer.a((ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup)null);
                  }
               }

               templeRunGamer.a(this.game.getMessages().getSidebarPlaying(), templeRunGamer);
            }
         } else {
            this.game.A();
         }
      }
   }
}
