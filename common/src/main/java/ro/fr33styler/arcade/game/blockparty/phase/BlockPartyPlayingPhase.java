package ro.fr33styler.arcade.game.blockparty.phase;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyDyeColor;
import ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram;
import ro.fr33styler.arcade.game.blockparty.music.BlockPartyMusic;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;
import ro.fr33styler.arcade.support.random.Randoms;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collections;
import java.util.List;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BlockPartyPlayingPhase implements Phase {
   private int phaseTimer;
   private int danceTicksRemaining;
   private double roundDurationSeconds;
   private final BlockPartyGame game;

   public BlockPartyPlayingPhase(BlockPartyGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.setStandings((BlockPartyGamer[])this.game.getGamers().toArray(new BlockPartyGamer[this.game.getGamers().size()]));
      this.game.getMap().getFloorZone().forEachBlock(block -> this.game.getRollbackQueue().add(block.getState()));
      BlockPartyFloorPattern blockPartyFloorPattern = BlockPartyFloorPattern.fromCuboid(this.game.getMap().getFloorZone());
      if (blockPartyFloorPattern == null) {
         this.game.getGamers().broadcast("The floor is not made of colored terracotta!");
         this.game.getPhase().stop();
      } else {
         this.game.setCurrentColor(blockPartyFloorPattern.pickRandomColor());
         if (this.game.getManager().getBlockPartySong() != null) {
            this.game.setMusic(new BlockPartyMusic(this.game.getManager().getBlockPartySong()));
         }

         this.game.getBossBar().setTitle(this.game.getMessages().getBossBarTitle());
         int index = 0;
         List list = this.game.getMap().getSpawns();

         for (BlockPartyGamer blockPartyGamer : this.game.getGamers()) {
            blockPartyGamer.teleport((Location)list.get(index++ % list.size()));
            this.game.getBossBar().addPlayer(blockPartyGamer.toPlayer());
            this.game.getCollisionTeam().addEntry(blockPartyGamer.toPlayer().getName());
            if (this.game.getMusic() != null && blockPartyGamer.isMusicEnabled()) {
               this.game.getMusic().addPlayer(blockPartyGamer.toPlayer());
            }

            blockPartyGamer.clearSidebar();
            blockPartyGamer.toPlayer().setGameMode(GameMode.SURVIVAL);
            blockPartyGamer.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
            blockPartyGamer.sendTitle(this.game.getMessages().getStartTitle(), this.game.getMessages().getStartSubtitle(), 0, 100, 20);
            blockPartyGamer.toPlayer().addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, false, false, false));
         }

         this.phaseTimer = 7;
         this.roundDurationSeconds = this.game.getSettings().getRoundSpeed();
         this.game.setRound(0);
         this.game.setFloorCleared(true);
         this.game.setDancingActive(false);
         Collections.shuffle(this.game.getFloorPatterns());
      }
   }

   public void stop() {
      this.game.getBossBar().removeAll();
      this.game.getCollisionTeam().clearEntries();
      if (this.game.getBlockHologram() != null) {
         this.game.getBlockHologram().remove(this.game.getViewers());
      }

      if (this.game.getMusic() != null) {
         this.game.getMusic().destroy();
         this.game.setMusic((ro.fr33styler.arcade.game.blockparty.music.BlockPartyMusic)null);
      }

      this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.game.getManager().getMessages().getGamePhasePlaying();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public String getVariable(String text) {
      return switch (text) {
         case "round" -> String.valueOf(this.game.getRound());
         case "rounds" -> this.game.getSettings().isNoRoundLimit() ? "∞" : String.valueOf(this.game.getTotalRounds());
         case "speed" -> Strings.formatFixedDecimal(this.roundDurationSeconds, 1);
         case "power_up_color" -> BlockPartyBlockHologram.chatColors[Randoms.current().nextInt(BlockPartyBlockHologram.chatColors.length)].toString();
         default -> null;
      };
   }

   public void onTick(long longVal) {
      if (longVal % 10L == 0L) {
         Cuboid cuboid = this.game.getMap().getFloorZone();
         Location location = Locations.midpoint(cuboid.getMin(), cuboid.getMax());
         VersionAdapters.get().spawnParticle(cuboid.getWorld(), ArcadeParticle.FIREWORKS_SPARK, location, 50, cuboid.getSizeX(), 2.0, cuboid.getSizeZ(), 0.0);
      }

      if (longVal % 20L == 0L) {
         if (this.game.isFloorCleared()) {
            if (this.phaseTimer > 0) {
               this.phaseTimer--;
            } else if (!this.game.getSettings().isNoRoundLimit() && this.game.getRound() == this.game.getTotalRounds()) {
               this.game.checkEndCondition();
            } else {
               this.game.setRound(this.game.getRound() + 1);
               this.game.setFloorCleared(false);
               if (this.roundDurationSeconds > 0.5 && this.game.getRound() % 2 == 0) {
                  this.roundDurationSeconds = this.roundDurationSeconds - this.game.getSettings().getSpeedDecay();
               }

               this.danceTicksRemaining = (int)(this.roundDurationSeconds * 20.0);

               for (BlockPartyGamer blockPartyGamer : this.game.getGamers()) {
                  if (!blockPartyGamer.isSpectator()) {
                     BlockPartyDyeColor currentColor = this.game.getCurrentColor();
                     ItemStack item = new ItemBuilder(currentColor.toColoredBlockType(this.game.getSettings().getFloorType()), currentColor.toArcadeColor())
                        .setDisplayName(currentColor.getDisplayName(this.game.getMessages()))
                        .build();
                     blockPartyGamer.toPlayer().getInventory().setItem(4, item);
                  }
               }
            }
         } else if (this.game.isDancingActive()) {
            if (this.phaseTimer > 0) {
               this.phaseTimer--;
            } else {
               this.phaseTimer = 2;
               this.game.setFloorCleared(true);
               this.game.setDancingActive(false);
               BlockPartyFloorPattern blockPartyFloorPattern = this.game.getRound() > this.game.getFloorPatterns().size()
                  ? (BlockPartyFloorPattern)Randoms.pickRandom(this.game.getFloorPatterns())
                  : (BlockPartyFloorPattern)this.game.getFloorPatterns().get(this.game.getRound() - 1);
               BlockPartyDyeColor[] blockPartyDyeColors = BlockPartyDyeColor.values();
               if (this.game.getSettings().isShuffleColors()) {
                  Randoms.shuffle(blockPartyDyeColors);
               }

               blockPartyFloorPattern.applyToFloor(this.game.getManager().getEngine().getPlatform(), this.game.getMap().getFloorZone(), blockPartyDyeColors, this.game.getSettings().getFloorType());
               this.game.setCurrentColor(blockPartyDyeColors[blockPartyFloorPattern.pickRandomColor().ordinal()]);
               if (this.game.getMusic() != null) {
                  this.game.getMusic().setPlaying(true);
               }

               if (this.game.getSettings().isPowerUps() && this.roundDurationSeconds >= 2.0 && Randoms.current().nextFloat() <= 0.3) {
                  int index = Randoms.current().nextInt(blockPartyFloorPattern.getWidth());
                  int index2 = Randoms.current().nextInt(blockPartyFloorPattern.getLength());
                  Block block = this.game.getMap().getFloorZone().getMin().getBlock().getRelative(index, 1, index2);
                  this.game.setBlockHologram(new BlockPartyBlockHologram(block, new Hologram(block.getLocation().add(0.5, 1.3, 0.5))));
                  this.game.getViewers().register(this.game.getBlockHologram().hologram());
                  block.setType(Material.JUKEBOX);
               }

               this.game.getBossBar().setTitle(this.game.getMessages().getFloorWaiting());

               for (BlockPartyGamer blockPartyGamer2 : this.game.getGamers()) {
                  blockPartyGamer2.sendActionBar(this.game.getMessages().getFloorWaiting());
                  if (!blockPartyGamer2.isSpectator()) {
                     blockPartyGamer2.toPlayer().getInventory().setItem(4, null);
                     if (this.game.getMap().getFloorZone().getMin().getY() > blockPartyGamer2.toPlayer().getLocation().getY()) {
                        blockPartyGamer2.eliminate();
                     } else {
                        blockPartyGamer2.sendMessage(this.game.getMessages().getPointsReceived());
                        blockPartyGamer2.setPoints(blockPartyGamer2.getPoints() + 1);
                     }
                  }
               }

               this.game.checkEndCondition();
            }
         }

         if (this.game.getRound() > 0 && this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            if (this.game.getBlockHologram() != null) {
               List list = TextRenderer.render(this.game.getMessages().getPowerUpBlock(), this);
               this.game.getBlockHologram().hologram().setLines(this.game.getManager().getEngine().getPlatform(), list);
            }

            for (BlockPartyGamer blockPartyGamer3 : this.game.getGamers()) {
               this.game.getViewers().update(blockPartyGamer3.toPlayer());
               blockPartyGamer3.updateSidebar(this.game.getMessages().getSidebarPlaying(), blockPartyGamer3);
            }
         }
      }

      if (!this.game.isFloorCleared() && !this.game.isDancingActive()) {
         if (this.danceTicksRemaining > 0) {
            if (this.danceTicksRemaining % 10 == 0) {
               String text = this.game.getCurrentColor().getColorFormat(this.game.getMessages()) + "█".repeat(Math.max(1, (this.danceTicksRemaining + 10) / 20));
               String text2 = text + "   §r§l" + this.game.getCurrentColor().getDisplayName(this.game.getMessages()).toUpperCase() + "   " + text;
               this.game.getBossBar().setTitle(text2);

               for (BlockPartyGamer blockPartyGamer4 : this.game.getGamers()) {
                  blockPartyGamer4.sendActionBar(text2);
                  if (this.danceTicksRemaining == 60) {
                     blockPartyGamer4.playSound(ArcadeSound.NOTE_HARP, 1.0F, 1.0F);
                     blockPartyGamer4.playSound(ArcadeSound.NOTE_BASS, 1.0F, 1.0F);
                  } else if (this.danceTicksRemaining == 40) {
                     blockPartyGamer4.playSound(ArcadeSound.NOTE_HARP, 1.0F, 0.8F);
                     blockPartyGamer4.playSound(ArcadeSound.NOTE_BASS, 1.0F, 0.8F);
                  } else if (this.danceTicksRemaining == 20) {
                     blockPartyGamer4.playSound(ArcadeSound.NOTE_HARP, 1.0F, 0.6F);
                     blockPartyGamer4.playSound(ArcadeSound.NOTE_BASS, 1.0F, 0.6F);
                  }
               }
            }

            this.danceTicksRemaining--;
         } else {
            this.game.getBossBar().setTitle(this.game.getMessages().getFloorStop());

            for (BlockPartyGamer blockPartyGamer5 : this.game.getGamers()) {
               blockPartyGamer5.sendActionBar(this.game.getMessages().getFloorStop());
               blockPartyGamer5.playSound(ArcadeSound.ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            }

            if (this.game.getBlockHologram() != null) {
               this.game.getBlockHologram().remove(this.game.getViewers());
            }

            this.game.getMap().getFloorZone().forEachBlock(block2 -> {
               if (BlockPartyDyeColor.fromBlock(block2) != this.game.getCurrentColor()) {
                  VersionAdapters.get().setBlock(this.game.getManager().getEngine().getPlatform(), block2, Material.AIR, 0);
               }
            });
            this.phaseTimer = 2;
            this.game.setDancingActive(true);
            if (this.game.getMusic() != null) {
               this.game.getMusic().setPlaying(false);
            }
         }
      }
   }
}
