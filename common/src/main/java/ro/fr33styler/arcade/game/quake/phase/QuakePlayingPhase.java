package ro.fr33styler.arcade.game.quake.phase;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class QuakePlayingPhase implements Phase {
   private final QuakeGame game;

   public QuakePlayingPhase(QuakeGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.setTimeLeft(this.game.getSettings().getTimeDuration());
      this.game.setGamers((QuakeGamer[])this.game.getGamers().toArray(new QuakeGamer[this.game.getGamers().size()]));
      int index = 0;
      List list = this.game.getMap().getSpawns();
      Collections.shuffle(list);

      for (QuakeGamer quakeGamer : this.game.getGamers()) {
         quakeGamer.teleport((Location)list.get(index++ % list.size()));
         this.game.getScoreboardTeam().addEntry(quakeGamer.getName());
         quakeGamer.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
         quakeGamer.toPlayer().addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, false, false, false));
         Integer integer = this.game.getSettings().getRailGunCustomModelData() == 0 ? null : this.game.getSettings().getRailGunCustomModelData();
         quakeGamer.toPlayer().getInventory().setItem(0, new ItemBuilder(this.game.getSettings().getRailGunMaterial()).setCustomModelData(integer).setDisplayName(this.game.getMessages().getRailGun()).setLore(this.game.getMessages().getRailGunLore()).build());
         quakeGamer.toPlayer().getInventory().setItem(1, new ItemBuilder(Material.COMPASS).setDisplayName(this.game.getMessages().getTrackingDevice()).build());
      }
   }

   public void stop() {
      this.game.getScoreboardTeam().clearEntries();
      this.game.setGamers((ro.fr33styler.arcade.game.quake.player.QuakeGamer[])null);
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
            Arrays.sort(this.game.getStandings(), Comparator.comparingInt(QuakeGamer::getKills).reversed());

            for (QuakeGamer quakeGamer : this.game.getGamers()) {
               quakeGamer.updateCompassTarget();
               quakeGamer.updateSidebar(this.game.getMessages().getSidebarPlaying(), quakeGamer);
            }

            this.game.setTimeLeft(this.game.getTimeLeft() - 1);
         } else {
            this.game.finishGame();
         }
      }

      for (QuakeGamer quakeGamer2 : this.game.getGamers()) {
         if (quakeGamer2.getShotCooldown() > 0) {
            quakeGamer2.setShotCooldown(quakeGamer2.getShotCooldown() - 1);
            if (quakeGamer2.getShotCooldown() > 0) {
               quakeGamer2.sendActionBar(this.game.getMessages().getRailGunCooldown());
            } else {
               quakeGamer2.sendActionBar("");
            }
         }

         if (quakeGamer2.getDashCooldown() > 0) {
            quakeGamer2.setDashCooldown(quakeGamer2.getDashCooldown() - 1);
         }
      }
   }
}
