package ro.fr33styler.arcade.game.partygames.round.avalanche.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.context.ConditionProvider;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.avalanche.map.AvalancheMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bukkit.Effect;
import org.bukkit.EntityEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class AvalancheRound extends PartyRound {
   private int waveCooldownTicks;
   private int wave = 1;
   private int countdownSeconds;
   private final Set<Block> set = new HashSet<>();
   private final List<Snowball> list = new ArrayList<>();

   public AvalancheRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getAvalancheName();
   }

   public AvalancheMap getRoundMap() {
      return this.game.getMap().getPartyGamesAvalanche();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new PartyRoundGamer();
   }

   @Override
   protected List<Text> getSidebarLines() {
      return this.game.getMessages().getAvalancheSidebar();
   }

   @Override
   public void prepareRound() {
      this.countdownSeconds = 8;

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
         }

         partyGamesGamer.setGamer(this.createRoundGamer());
         partyGamesGamer.sendMessages(this.game.getMessages().getAvalancheStart(), this.game);
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.getBossBar().setVisible(true);
      if (this.game.getGamers().getAliveCount() <= 1) {
         this.finishRound();
      }
   }

   @Override
   public void finishRound() {
      this.list.forEach(Entity::remove);
      this.list.clear();
      this.set.forEach(block -> block.setType(Material.AIR));
      this.set.clear();
      this.game.getBossBar().setVisible(false);
      if (this.wave > 10) {
         this.game.getBlockedActions().add(GameAction.DAMAGE);
         this.game.getBlockedActions().add(GameAction.ATTACK);
      }

      super.finishRound();
   }

   @Override
   public void cleanupRound() {
      this.wave = 1;
      this.waveCooldownTicks = 0;
      super.cleanupRound();
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "wave" -> String.valueOf(this.wave);
         case "countdown" -> this.game.isRoundEnding() ? String.valueOf(this.countdownSeconds) : null;
         case "safe_points" -> String.valueOf(this.set.size());
         default -> super.getVariable(text);
      };
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.waveCooldownTicks == 0) {
            if (this.countdownSeconds == 8) {
               this.countdownSeconds = 3;
               int index = 1;
               if (this.wave < 7) {
                  index = 4;
                  this.countdownSeconds = 9 - this.wave;
               } else if (this.wave < 9) {
                  index = 10 - this.wave;
               }

               this.set.forEach(block -> block.setType(Material.AIR));
               this.set.clear();

               while (this.set.size() < index) {
                  Block block2 = this.getRoundMap().getFloorZone().getMin().getBlock();
                  Block block3 = this.getRoundMap().getFloorZone().getMax().getBlock();
                  int index2 = Randoms.current().nextInt(block2.getX(), block3.getX());
                  int index3 = Randoms.current().nextInt(block2.getZ(), block3.getZ());
                  Block block4 = this.getRoundMap().getFloorZone().getWorld().getBlockAt(index2, block3.getY() + 4, index3);
                  if (this.set.add(block4)) {
                     block4.setType(VersionAdapters.get().resolveMaterial(ArcadeMaterial.OAK_SLAB));
                     block4.getWorld().playEffect(block4.getLocation(), Effect.STEP_SOUND, block4.getType());
                  }
               }

               for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
                  partyGamesGamer.sendMessage(this.game.getMessages().getAvalancheStartsIn(), this);
                  if (this.wave == 10) {
                     partyGamesGamer.sendMessage(this.game.getMessages().getAvalancheCanHit());
                  }
               }

               if (this.wave == 10) {
                  this.game.getBlockedActions().remove(GameAction.DAMAGE);
                  this.game.getBlockedActions().remove(GameAction.ATTACK);
               }
            }

            if (this.countdownSeconds > 0) {
               if (this.countdownSeconds < 4) {
                  this.game.getGamers().forEach(partyGamesGamer2 -> partyGamesGamer2.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F));
               }

               this.game.getBossBar().setTitle(this.game.getMessages().getAvalancheBossBarNext().render(this));
               this.countdownSeconds--;
            } else {
               this.waveCooldownTicks = 1;
               this.countdownSeconds = 1;
               this.getRoundMap().getFloorZone().forEachBlock(block5 -> {
                  Location location = block5.getLocation().add(0.5, 20 + Randoms.current().nextInt(0, 5), 0.5);
                  if (location.getBlock().isEmpty()) {
                     this.list.add((Snowball)block5.getWorld().spawn(location, Snowball.class));
                  }
               });
            }
         } else if (this.waveCooldownTicks == 1) {
            if (this.countdownSeconds > 0) {
               this.countdownSeconds--;
            } else {
               this.wave++;
               this.waveCooldownTicks = 0;
               this.list.clear();
               this.countdownSeconds = 8;

               for (PartyGamesGamer partyGamesGamer3 : this.game.getGamers()) {
                  Player player = partyGamesGamer3.toPlayer();
                  Block block6 = player.getLocation().getBlock();
                  if (!partyGamesGamer3.isSpectator()) {
                     int index4 = this.getRoundMap().getFloorZone().getMax().getBlockY() + 4;
                     if (!this.set.contains(player.getWorld().getBlockAt(block6.getX(), index4, block6.getZ()))) {
                        partyGamesGamer3.setTemporarySpectator(true);
                        player.teleport(this.getRoundMap().getSpectator());
                        player.playEffect(EntityEffect.HURT);

                        for (PartyGamesGamer partyGamesGamer4 : this.game.getGamers()) {
                           if (!partyGamesGamer4.isSpectator()) {
                              partyGamesGamer4.getGamer().setScore(partyGamesGamer4.getGamer().getScore() + 1);
                           }
                        }

                        if (this.game.getGamers().getAliveCount() <= 1) {
                           this.finishRound();
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      if (this.waveCooldownTicks == 1 && longVal % 5L == 0L) {
         Context context = Contexts.ofConditions((ConditionProvider) text -> text.equals("COVER") ? longVal % 10L == 0L : null);
         this.game.getBossBar().setTitle(this.game.getMessages().getAvalancheBossBarCover().render(context));
      }

      super.onTick(longVal);
   }
}
