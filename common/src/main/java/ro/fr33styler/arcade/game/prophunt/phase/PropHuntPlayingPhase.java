package ro.fr33styler.arcade.game.prophunt.phase;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayDeque;
import java.util.List;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class PropHuntPlayingPhase implements Phase {
   private final PropHuntGame game;

   public PropHuntPlayingPhase(PropHuntGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.setTimeLeft(this.game.getSettings().getTimeDuration());
      this.game.setGamers((PropHuntGamer[])this.game.getGamers().toArray(new PropHuntGamer[this.game.getGamers().size()]));
      this.game.getMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getEngine().getPlugin(), chunk));

      for (Location location : this.game.getMap().getToolSpawns()) {
         ItemBuilder itemBuilder = new ItemBuilder((Material)Randoms.pickRandom(this.game.getSettings().getToolsMaterial()));
         if (this.game.getSettings().getPropToolCustomModelData() > 0) {
            itemBuilder.setCustomModelData(this.game.getSettings().getPropToolCustomModelData());
         }

         PropHuntProp propHuntProp = this.game.getManager().getPropHuntPropFactory().createProp(PropHuntPropType.TOOL, itemBuilder.build(), location);
         this.game.getProps().put(propHuntProp.getUniqueId(), propHuntProp);
      }

      for (Location location2 : this.game.getMap().getBlockSpawns()) {
         Material material = (Material)Randoms.pickRandom(this.game.getSettings().getBlocksMaterial());
         ItemBuilder itemBuilder2 = new ItemBuilder(material);
         if (this.game.getSettings().getPropBlockCustomModelData() > 0) {
            itemBuilder2.setCustomModelData(this.game.getSettings().getPropBlockCustomModelData());
         }

         PropHuntProp propHuntProp2 = this.game.getManager().getPropHuntPropFactory().createProp(material == Material.TNT ? PropHuntPropType.TNT : PropHuntPropType.BLOCK, itemBuilder2.build(), location2);
         this.game.getProps().put(propHuntProp2.getUniqueId(), propHuntProp2);
      }

      List<PropHuntGamer> list = this.game.getGamers().toList();
      PropHuntGamer propHuntGamer = (PropHuntGamer)Randoms.pickRandom(list);
      this.assignSeeker(propHuntGamer);
      ArrayDeque arrayDeque = new ArrayDeque(this.game.getProps().values());

      for (PropHuntGamer propHuntGamer2 : list) {
         if (propHuntGamer != propHuntGamer2 && !arrayDeque.isEmpty()) {
            this.assignHider(propHuntGamer2, (PropHuntProp)arrayDeque.poll());
         }
      }

      for (PropHuntGamer propHuntGamer3 : this.game.getHiderTeam().getList()) {
         DefaultEngine defaultEngine = this.game.getManager().getEngine();
         PlayerVisibility.hideFromRegistry(this.game.getEngine().getPlugin(), propHuntGamer3.toPlayer(), this.game.getGamers());
         this.game.getHiderTeam().getScoreboardTeam().sendPacket(defaultEngine.getPlatform(), propHuntGamer3.toPlayer(), "§a", "", TeamVisibility.ALWAYS);
      }
   }

   private void assignSeeker(PropHuntGamer propHuntGamer) {
      Player player = propHuntGamer.toPlayer();
      propHuntGamer.setTeam(this.game.getSeekerTeam());
      this.game.getSeekerTeam().getList().add(propHuntGamer);
      this.game.getSeekerTeam().getScoreboardTeam().addEntry(player.getName());
      propHuntGamer.setGracePeriod(this.game.getSettings().getGracePeriod());
      propHuntGamer.teleport(this.game.getMap().getSeekerGraceSpawn());
      VersionAdapters.get().setMaxHealth(player, 20.0);
      player.setHealth(20.0);
      player.setGameMode(GameMode.SURVIVAL);
      this.game.getManager().getEngine().getPlatform().sendHealthUpdate(player);
      propHuntGamer.giveSeekerKit();
      propHuntGamer.sendMessages(this.game.getMessages().getSeekerStart());
      propHuntGamer.sendTitle(this.game.getMessages().getTitleSeekerStart(), this.game.getMessages().getSubtitleSeekerStart().render(propHuntGamer), 0, 40, 0);
      propHuntGamer.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
   }

   private void assignHider(PropHuntGamer propHuntGamer, PropHuntProp propHuntProp) {
      Player player = propHuntGamer.toPlayer();
      propHuntGamer.setTeam(this.game.getHiderTeam());
      this.game.getHiderTeam().getList().add(propHuntGamer);
      this.game.getHiderTeam().getScoreboardTeam().addEntry(player.getName());
      propHuntGamer.teleport(propHuntProp.getLocation());
      propHuntGamer.setProp(propHuntProp);
      propHuntProp.setOwner(player);
      VersionAdapters.get().setMaxHealth(player, 6.0);
      player.setHealth(6.0);
      propHuntGamer.givePropStick();
      player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, true, true));
      propHuntGamer.sendMessages(this.game.getMessages().getHiderStart());
      propHuntGamer.sendTitle(this.game.getMessages().getTitleHiderStart(), this.game.getMessages().getSubtitleHiderStart(), 0, 40, 0);
      propHuntGamer.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
   }

   public void stop() {
      this.game.getHiderTeam().getList().forEach(propHuntGamer -> PlayerVisibility.showToRegistry(this.game.getEngine().getPlugin(), propHuntGamer.toPlayer(), this.game.getGamers()));
      this.game.getHiderTeam().clear();
      this.game.getSeekerTeam().getList().forEach(PropHuntGamer::clearInspectionMarkers);
      this.game.getSeekerTeam().clear();
      this.game.getProps().values().forEach(PropHuntProp::destroy);
      this.game.getProps().clear();
      this.game.setGamers((ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer[])null);
      this.game.getMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getEngine().getPlugin(), chunk));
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
         if (this.game.getTimeLeft() <= 0) {
            this.game.finishGame(this.game.getHiderTeam());

            for (PropHuntGamer propHuntGamer : this.game.getGamers()) {
               propHuntGamer.sendTitle(this.game.getMessages().getTitleHidersWon(), this.game.getMessages().getTitleHidersWonOnTime(), 0, 80, 0);
            }

            return;
         }

         for (PropHuntGamer propHuntGamer2 : this.game.getGamers()) {
            propHuntGamer2.tickSecond();
            propHuntGamer2.updateSidebar(this.game.getMessages().getSidebarPlaying(), propHuntGamer2);
         }

         this.game.setTimeLeft(this.game.getTimeLeft() - 1);
      }

      if (longVal % 5L == 0L) {
         for (PropHuntGamer propHuntGamer3 : this.game.getSeekerTeam().getList()) {
            propHuntGamer3.tickHeartbeat();
         }
      }
   }
}
