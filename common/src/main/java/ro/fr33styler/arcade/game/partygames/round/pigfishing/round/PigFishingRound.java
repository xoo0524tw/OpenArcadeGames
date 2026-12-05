package ro.fr33styler.arcade.game.partygames.round.pigfishing.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingMap;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.player.PigFishingGamer;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class PigFishingRound extends PartyRound {
   private int remainingSeconds;
   private int openHolesTimer;
   private final Set<Entity> set = new HashSet<>();

   public PigFishingRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Set<Entity> getPigs() {
      return this.set;
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getPigFishingName();
   }

   public PigFishingMap getRoundMap() {
      return this.game.getMap().getPartyGamesPigFishing();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new PigFishingGamer(null);
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getPigFishingPlayTime();
      this.game.setGameEnding(true);
      int index = 0;
      PigFishingLane[] pigFishingLanes = this.getRoundMap().getColorsData().values().toArray(new PigFishingLane[0]);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
            partyGamesGamer.setGamer(this.createRoundGamer());
         } else {
            PigFishingLane pigFishingLane = pigFishingLanes[index++];
            partyGamesGamer.toPlayer().setWalkSpeed(0.0F);
            partyGamesGamer.teleport(pigFishingLane.getSpawn());
            partyGamesGamer.setGamer(new PigFishingGamer(pigFishingLane));
         }

         partyGamesGamer.sendMessages(this.game.getMessages().getPigFishingStart());
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.setGameEnding(false);
      this.game.getBlockedActions().remove(GameAction.INTERACT);
      if (VersionAdapters.get().isLegacyPigFishingGuard()) {
         this.game.getBlockedActions().remove(GameAction.ATTACK);
      }
      this.game.getBossBar().setVisible(true);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         Player player = partyGamesGamer.toPlayer();
         player.setWalkSpeed(0.2F);
         player.getInventory().setItem(0, new ItemBuilder(Material.FISHING_ROD).setUnbreakable(true).build());
      }
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.game.getBlockedActions().add(GameAction.INTERACT);
      if (VersionAdapters.get().isLegacyPigFishingGuard()) {
         this.game.getBlockedActions().add(GameAction.DAMAGE);
      }
      this.game.getBossBar().setVisible(false);
      this.closeHoles();
      this.set.forEach(Entity::remove);
      this.set.clear();
   }

   private void closeHoles() {
      for (PigFishingLane pigFishingLane : this.getRoundMap().getColorsData().values()) {
         pigFishingLane.getHoleZone().forEachBlock(block -> {
            if (block.getType() == VersionAdapters.get().resolveMaterial(ArcadeMaterial.STICKY_PISTON)) {
               Block block2 = block.getRelative(BlockFace.DOWN);
               this.game.getRollbackQueue().add(block2.getState());
               VersionAdapters.get().setColoredBlock(this.game.getEngine().getPlatform(), block2, ColoredBlockType.WOOL, ArcadeColor.WHITE);
            }
         });
      }
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.remainingSeconds <= 0) {
            this.finishRound();
            return;
         }

         this.remainingSeconds--;
         if (this.openHolesTimer > 0) {
            this.openHolesTimer--;
            if (this.openHolesTimer == 0) {
               this.closeHoles();
            }
         }

         if (Randoms.current().nextBoolean() && this.set.size() < 15) {
            Pig pig = (Pig)this.getRoundMap().getPigSpawn().getWorld().spawn(this.getRoundMap().getPigSpawn(), Pig.class);
            if (Randoms.current().nextFloat() <= 0.05) {
               pig.setBaby();
               pig.setCustomName(this.game.getMessages().getPigFishingSuperBacon());
               pig.setCustomNameVisible(true);
            }

            pig.setVelocity(new Vector(0.0, -0.2, 0.0));
            pig.setSaddle(true);
            this.set.add(pig);
         }

         Iterator iterator = this.set.iterator();

         while (iterator.hasNext()) {
            Entity entity = (Entity)iterator.next();
            Location location = entity.getLocation();
            if (this.game.getMessages().getPigFishingSuperBacon().equals(entity.getCustomName())) {
               VersionAdapters.get().spawnParticle(location.getWorld(), ArcadeParticle.HAPPY_VILLAGER, location, 10, 0.3, 0.5, 0.3, 0.0);
            }

            for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
               if (!partyGamesGamer.isSpectator()) {
                  PigFishingGamer pigFishingGamer = (PigFishingGamer)partyGamesGamer.getGamer();
                  if (pigFishingGamer.getPigFishingLane().getHoleZone().contains(location)) {
                     pigFishingGamer.setScore(pigFishingGamer.getScore() + 1);
                     partyGamesGamer.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
                     VersionAdapters.get().spawnParticle(location.getWorld(), ArcadeParticle.LAVA, location, 50, 2.0, 5.0, 2.0, 0.0);
                     if (this.game.getMessages().getPigFishingSuperBacon().equals(entity.getCustomName())) {
                        for (PigFishingLane pigFishingLane : this.getRoundMap().getColorsData().values()) {
                           if (pigFishingLane != pigFishingGamer.getPigFishingLane()) {
                              pigFishingLane.getHoleZone().forEachBlock(block -> {
                                 if (block.getType() == VersionAdapters.get().resolveMaterial(ArcadeMaterial.STICKY_PISTON)) {
                                    Block block2 = block.getRelative(BlockFace.DOWN);
                                    this.game.getRollbackQueue().add(block2.getState());
                                    block2.setType(Material.REDSTONE_BLOCK);
                                 }
                              });
                           }
                        }

                        this.openHolesTimer = 11;
                     }

                     entity.remove();
                     iterator.remove();
                     break;
                  }
               }
            }
         }

         this.sortStandings();
         this.game.getBossBar().setTitle(this.game.getMessages().getBossBarTimeLeft().render(this));
      }

      super.onTick(longVal);
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("countdown")) {
         return this.game.isRoundEnding() ? String.valueOf(this.remainingSeconds) : null;
      } else {
         return super.getVariable(text);
      }
   }
}
