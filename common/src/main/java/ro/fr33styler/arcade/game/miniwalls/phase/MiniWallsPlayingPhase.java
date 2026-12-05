package ro.fr33styler.arcade.game.miniwalls.phase;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.support.random.Randoms;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class MiniWallsPlayingPhase implements Phase {
   private final MiniWallsGame game;

   public MiniWallsPlayingPhase(MiniWallsGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.b(this.game.getSettings().getWallFall());
      this.game.setGamers((MiniWallsGamer[])this.game.getGamers().a(new MiniWallsGamer[this.game.getGamers().size()]));
      this.game.getMap().getPlayZone().b(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
      this.b();
      this.game.getScoreboard().getOrCreateObjective().a(true);
      this.game.getScoreboard().getOrCreateObjective().a(this.game.getMessages().getTeamHealth());

      for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
         if (!miniWallsTeamContext.getMembers().isEmpty()) {
            Wither wither = this.game.getManager().getMiniWallsEntityFactory().spawnWither(miniWallsTeamContext.getTeamSettings().getWitherSpawn(), livingEntity -> {
               MiniWallsGamer miniWallsGamer = (MiniWallsGamer)this.game.getGamers().a(livingEntity);
               return miniWallsGamer != null && !miniWallsGamer.f() && miniWallsGamer.getTeamContext() == miniWallsTeamContext;
            }, () -> {
               for (MiniWallsGamer miniWallsGamer2 : miniWallsTeamContext.getMembers()) {
                  miniWallsGamer2.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
               }
            });
            VersionAdapters.get().configureMiniWallsWither(wither, miniWallsTeamContext.getFormattedName());
            miniWallsTeamContext.setWither(wither);
            Hologram hologram = new Hologram(wither.getLocation().add(0.0, 1.8, 0.0));
            miniWallsTeamContext.setHologram(hologram);
            this.game.getViewers().a(hologram);
         }

         for (MiniWallsGamer miniWallsGamer3 : miniWallsTeamContext.getMembers()) {
            miniWallsGamer3.setTeamContext(miniWallsTeamContext);
            Player player = miniWallsGamer3.toPlayer();
            Players.a(this.game.getManager().getEngine().getPlatform(), player);
            player.teleport(miniWallsTeamContext.getTeamSettings().getSpawn());
            miniWallsGamer3.getKit2().a(miniWallsGamer3, true);
            miniWallsTeamContext.getScoreboardTeam().addEntry(player.getName());
            miniWallsGamer3.playSound(ArcadeSound.NOTE_PLING, 1.0F, 1.0F);
            miniWallsGamer3.sendTitle(this.game.getMessages().getTeamStart().a(miniWallsGamer3), "", 0, 80, 0);
            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
            player.getEquipment()
               .setHelmet(new ItemBuilder(Material.LEATHER_HELMET).setLeatherColor(miniWallsTeamContext.getTeamSettings().getColor().getColor()).setUnbreakable(true).addFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).build());
            player.getEquipment()
               .setChestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherColor(miniWallsTeamContext.getTeamSettings().getColor().getColor()).setUnbreakable(true).addFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).build());
            player.getEquipment()
               .setLeggings(new ItemBuilder(Material.LEATHER_LEGGINGS).setLeatherColor(miniWallsTeamContext.getTeamSettings().getColor().getColor()).setUnbreakable(true).addFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).build());
            player.getEquipment().setBoots(new ItemBuilder(Material.DIAMOND_BOOTS).setUnbreakable(true).addFlags(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).build());
         }
      }

      this.game.getMap().getPlayZone().a(block -> {
         if (!block.isEmpty() && !this.game.a(block, 0, false)) {
            this.game.getBlockDistanceIndex().a(block);
         }
      });
   }

   private void b() {
      List<MiniWallsGamer> list = this.game.getGamers().d();
      int index = Math.max(2, (list.size() - 1) / (this.game.getMap().getMaximumPlayers() / 4) + 1);
      int index2 = Math.max(1, list.size() / index);
      int index3 = list.size() % index;
      MiniWallsTeamContext[] miniWallsTeamContexts = new MiniWallsTeamContext[index];
      System.arraycopy(this.game.getTeamContexts(), 0, miniWallsTeamContexts, 0, index);

      for (MiniWallsGamer miniWallsGamer : list) {
         MiniWallsTeamContext miniWallsTeamContext = miniWallsGamer.getTeamContext3();
         if (miniWallsTeamContext != null) {
            miniWallsTeamContext.setWitherKills(miniWallsTeamContext.getWitherKills() + 1);
         }
      }

      Arrays.sort(miniWallsTeamContexts, Comparator.comparingInt(MiniWallsTeamContext::getWitherKills).reversed().thenComparingInt(MiniWallsTeamContext::getColorIndex));

      for (int index4 = 0; index4 < miniWallsTeamContexts.length; index4++) {
         miniWallsTeamContexts[index4].setWitherDamagedCount(index4);
      }

      Randoms.b(miniWallsTeamContexts);
      this.b(miniWallsTeamContexts, list, index2, index3);
      Collections.shuffle(list);
      this.a(miniWallsTeamContexts, list, index2, index3);

      for (MiniWallsTeamContext miniWallsTeamContext2 : miniWallsTeamContexts) {
         int index5 = miniWallsTeamContext2.getWitherDamagedCount() < index3 ? index2 + 1 : index2;

         while (!list.isEmpty() && miniWallsTeamContext2.getMembers().size() < index5) {
            miniWallsTeamContext2.getMembers().add((MiniWallsGamer)list.remove(list.size() - 1));
         }
      }
   }

   private void a(MiniWallsTeamContext[] miniWallsTeamContexts, List<MiniWallsGamer> list, int index, int index2) {
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         MiniWallsGamer miniWallsGamer = (MiniWallsGamer)iterator.next();
         MiniWallsTeamContext miniWallsTeamContext = miniWallsGamer.getTeamContext3();
         if (miniWallsTeamContext != null) {
            int index3 = miniWallsTeamContext.getWitherDamagedCount() < index2 ? index + 1 : index;
            if (miniWallsTeamContexts.length > miniWallsTeamContext.getWitherDamagedCount() && miniWallsTeamContext.getMembers().size() < index3) {
               miniWallsTeamContext.getMembers().add(miniWallsGamer);
               iterator.remove();
            }

            miniWallsGamer.setTeamContext3((ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext)null);
         }
      }
   }

   private void b(MiniWallsTeamContext[] miniWallsTeamContexts, List<MiniWallsGamer> list, int index, int index2) {
      HashMap<UUID, List<MiniWallsGamer>> map = new HashMap<>();

      for (MiniWallsGamer miniWallsGamer : list) {
         Party party = miniWallsGamer.d();
         if (party != null && party.size() > 1) {
            map.computeIfAbsent(party.getLeader(), uuid -> new ArrayList<>()).add(miniWallsGamer);
         }
      }

      Iterator iterator = map.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry = (Entry)iterator.next();
         MiniWallsGamer miniWallsGamer2 = (MiniWallsGamer)this.game.getGamers().a((UUID)entry.getKey());
         if (miniWallsGamer2 != null && miniWallsGamer2.getTeamContext3() != null) {
            MiniWallsTeamContext miniWallsTeamContext = miniWallsGamer2.getTeamContext3();
            int index3 = miniWallsTeamContext.getWitherDamagedCount() < index2 ? index + 1 : index;
            if (miniWallsTeamContexts.length > miniWallsTeamContext.getWitherDamagedCount() && this.a(list, (List<MiniWallsGamer>)entry.getValue(), miniWallsTeamContext, index3)) {
               iterator.remove();
            }
         }
      }

      for (Entry entry2 : map.entrySet()) {
         for (MiniWallsTeamContext miniWallsTeamContext2 : miniWallsTeamContexts) {
            if (this.a(list, (List<MiniWallsGamer>)entry2.getValue(), miniWallsTeamContext2, miniWallsTeamContext2.getWitherDamagedCount() < index2 ? index + 1 : index)) {
               Randoms.b(miniWallsTeamContexts);
               break;
            }
         }
      }
   }

   private boolean a(List<MiniWallsGamer> list, List<MiniWallsGamer> list2, MiniWallsTeamContext miniWallsTeamContext, int index) {
      if (index - miniWallsTeamContext.getMembers().size() >= list2.size()) {
         miniWallsTeamContext.getMembers().addAll(list2);
         list.removeAll(list2);
         return true;
      } else {
         return false;
      }
   }

   public void stop() {
      this.game.getViewers().a();
      this.game.z().forEach(Entity::remove);
      this.game.z().clear();
      this.game.a(0);
      this.game.getBlockDistanceIndex().a();
      this.game.s().clear();
      this.game.setMiniWallsStage(MiniWallsStage.WALLS_FALL);
      this.game.getScoreboard().getOrCreateObjective().a(false);

      for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
         if (miniWallsTeamContext.isWitherAlive()) {
            miniWallsTeamContext.getWither().remove();
         }

         miniWallsTeamContext.setWither((org.bukkit.entity.Wither)null);
         miniWallsTeamContext.setHologram((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);

         for (MiniWallsGamer miniWallsGamer : miniWallsTeamContext.getMembers()) {
            miniWallsTeamContext.getScoreboardTeam().removeEntry(miniWallsGamer.toPlayer().getName());
         }

         miniWallsTeamContext.getMembers().clear();
         miniWallsTeamContext.setWitherKills(0);
      }

      this.game.A().forEach((uuid, miniWallsTeam) -> {
         this.game.getManager().getSessions().e().remove(uuid);
         this.game.getManager().a(uuid, miniWallsTeam);
      });
      this.game.A().clear();
      this.game.getMap().getPlayZone().b(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
      this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.game.getManager().getMessages().getGamePhasePlaying();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   private void c() {
      for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
         if (miniWallsTeamContext.isWitherAlive()) {
            ChatColor chatColor = miniWallsTeamContext.getTeamSettings().getColor().getChatColor();
            double doubleVal = Math.max(0L, Math.min(100L, Math.round(miniWallsTeamContext.getWither().getHealth())));
            String text = chatColor + Strings.a('█', chatColor.getChar(), '7', 10, doubleVal / 100.0) + " " + chatColor + doubleVal + "%";
            miniWallsTeamContext.getHologram().a(this.game.getManager().getEngine().getPlatform(), new String[]{text, this.game.getMessages().getTeamWitherName().a(miniWallsTeamContext)});
            miniWallsTeamContext.getMembers().forEach(miniWallsGamer -> miniWallsGamer.sendActionBar(this.game.getMessages().getWitherActionbarAlive().a(miniWallsGamer) + text));
         } else {
            miniWallsTeamContext.getMembers().forEach(miniWallsGamer2 -> miniWallsGamer2.b(this.game.getMessages().getWitherActionbarDead()));
         }
      }
   }

   private void d() {
      if (this.game.B() <= 0) {
         this.game.b(15);
         this.game.setPhase(this.game.getPhaseLifecycle().getEnding());

         for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
            miniWallsGamer.sendTitle(this.game.getMessages().getEndDraw(), "", 20, 80, 20);
         }
      }
   }

   private void e() {
      if (this.game.B() > 0) {
         if (this.game.B() <= 5) {
            for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
               miniWallsGamer.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
               miniWallsGamer.sendTitle("", this.game.getMessages().getWallsFall().a(this.game), 0, 40, 0);
            }
         }
      } else {
         for (Cuboid cuboid : this.game.getMap().getWalls()) {
            cuboid.a(block -> {
               this.game.getRollbackQueue().add(block.getState());
               block.setType(Material.AIR);
               if (block.getY() == cuboid.b().getBlockY()) {
                  Block block2 = block.getRelative(BlockFace.DOWN);
                  if (block2.getType() == Material.DIRT) {
                     block2.setType(VersionAdapters.get().resolveMaterial(ArcadeMaterial.GRASS_BLOCK));
                  }
               }
            });
         }

         for (MiniWallsGamer miniWallsGamer2 : this.game.getGamers()) {
            miniWallsGamer2.playSound(ArcadeSound.WITHER_DEATH, 1.0F, 1.0F);
            miniWallsGamer2.sendTitle("", this.game.getMessages().getWallsFallen(), 0, 35, 10);
         }

         this.game.setMiniWallsStage(MiniWallsStage.MID_GAME);
         this.game.b(this.game.getSettings().getMidGameDuration());
      }
   }

   private void f() {
      if (this.game.B() > 0) {
         if (this.game.B() % 2 != 0) {
            return;
         }

         for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
            if (miniWallsTeamContext.isWitherAlive()) {
               Wither wither = miniWallsTeamContext.getWither();
               if (this.game.getSettings().isMiniWitherDecay() && wither.getHealth() >= 2.0) {
                  wither.setHealth(wither.getHealth() - 1.0);
               }

               double doubleVal = 0.0;
               MiniWallsGamer miniWallsGamer = null;
               Location location = wither.getLocation();

               for (MiniWallsGamer miniWallsGamer2 : this.game.getGamers()) {
                  if (miniWallsGamer2.getTeamContext() != miniWallsTeamContext) {
                     Player player = miniWallsGamer2.toPlayer();
                     double doubleVal2 = wither.getLocation().distanceSquared(player.getLocation());
                     if (!miniWallsGamer2.f() && doubleVal2 <= 115.6 && (miniWallsGamer == null || doubleVal > doubleVal2) && wither.hasLineOfSight(player)) {
                        miniWallsGamer = miniWallsGamer2;
                        doubleVal = doubleVal2;
                     }
                  }
               }

               if (miniWallsGamer != null) {
                  Location location2 = miniWallsGamer.toPlayer().getLocation();
                  Vector vector = location2.subtract(location.getX(), location.getY(), location.getZ()).toVector().normalize();
                  wither.getWorld().playSound(wither.getLocation(), VersionAdapters.get().resolveSound(ArcadeSound.WITHER_SHOOT), 1.0F, 1.0F);
                  this.game.getManager().getMiniWallsEntityFactory().spawnWitherSkull(wither, vector.multiply(this.game.getSettings().getMiniWitherSkullSpeed()), entity -> {
                     MiniWallsGamer miniWallsGamer3 = (MiniWallsGamer)this.game.getGamers().a(entity);
                     return miniWallsGamer3 != null && !miniWallsGamer3.f() && miniWallsGamer3.getTeamContext() != miniWallsTeamContext;
                  });
               }
            }
         }
      } else {
         this.game.E();
         if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.a();
         }
      }
   }

   public void a() {
      this.game.b(this.game.getSettings().getDeathMatchDuration());
      this.game.setMiniWallsStage(MiniWallsStage.DEATH_MATCH);

      for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
         if (miniWallsTeamContext.isWitherAlive()) {
            miniWallsTeamContext.getWither().remove();
            this.game.getViewers().b(miniWallsTeamContext.getHologram());
            miniWallsTeamContext.setHologram((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);
         }

         for (MiniWallsGamer miniWallsGamer : miniWallsTeamContext.getMembers()) {
            Player player = miniWallsGamer.toPlayer();
            player.getInventory().addItem(new ItemStack[]{new ItemStack(Material.COMPASS)});
            VersionAdapters.get().playSound(player, ArcadeSound.WITHER_DEATH, 1.0F, 1.0F);
            miniWallsGamer.sendTitle(this.game.getMessages().getDeathmatchStartTitle(), this.game.getMessages().getDeathmatchStartSubtitle(), 5, 40, 5);
         }
      }

      this.game.A().forEach((uuid, miniWallsTeam) -> {
         if (miniWallsTeam.getTeamContext().getMembers().isEmpty()) {
            miniWallsTeam.b(1);
         }

         this.game.getManager().getSessions().e().remove(uuid);
         this.game.getManager().a(uuid, miniWallsTeam);
      });
      this.game.A().clear();
      this.game.E();
   }

   private void g() {
      double doubleVal = this.game.getBlockDistanceIndex().b() / (1.0 + (this.game.B() - 2) * 4.0);
      this.game.a(this.game.p() + doubleVal);

      while (this.game.p() >= 1.0) {
         for (Block block : this.game.getBlockDistanceIndex().c()) {
            this.game.getRollbackQueue().add(block.getState());
            if (this.game.q() > 0) {
               this.game.a(this.game.q() - 1);
            } else {
               this.game.a(Randoms.a().nextInt(50, 60));
               Location location = block.getLocation();
               VersionAdapters.get().spawnFallingBlock(location.add(0.5, 0.5, 0.5), block);
               VersionAdapters.get().playSound(location.getWorld(), location, ArcadeSound.SNOW_STEP, 1.0F, 1.0F);
            }

            block.setType(Material.AIR, false);
         }

         this.game.a(this.game.p() - 1.0);
      }
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.game.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH) {
            this.d();
         } else {
            this.c();
         }

         if (this.game.getMiniWallsStage() == MiniWallsStage.WALLS_FALL) {
            this.e();
         } else if (this.game.getMiniWallsStage() == MiniWallsStage.MID_GAME) {
            this.f();
         }

         for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
            Player player = miniWallsGamer.toPlayer();
            this.game.getViewers().b(player);
            miniWallsGamer.a(this.game.getMessages().getSidebarPlaying(), miniWallsGamer);
            this.game.getScoreboard().getOrCreateObjective().a(player.getName(), Math.ceil(player.getHealth()));
            if (this.game.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH && !miniWallsGamer.g()) {
               MiniWallsGamer miniWallsGamer2 = miniWallsGamer.A();
               if (miniWallsGamer2 != null) {
                  player.setCompassTarget(miniWallsGamer2.toPlayer().getLocation());
               }
            }
         }

         this.game.b(this.game.B() - 1);
      }

      if (this.game.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH) {
         if (longVal % 5L == 0L) {
            this.g();
         }

         if (longVal % 20L == 0L) {
            Iterator iterator = this.game.s().entrySet().iterator();

            while (iterator.hasNext()) {
               Entry entry = (Entry)iterator.next();
               if ((Integer)entry.getValue() > 0) {
                  entry.setValue((Integer)entry.getValue() - 1);
               } else {
                  ((Block)entry.getKey()).setType(Material.AIR);
                  iterator.remove();
               }
            }
         }
      }

      for (MiniWallsGamer miniWallsGamer3 : this.game.getGamers()) {
         miniWallsGamer3.b(longVal);
      }
   }
}
