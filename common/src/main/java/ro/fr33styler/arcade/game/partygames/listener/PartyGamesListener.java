package ro.fr33styler.arcade.game.partygames.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.item.material.Materials;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.round.AnimalSlaughterRound;
import ro.fr33styler.arcade.game.partygames.round.avalanche.round.AvalancheRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.player.FrozenFloorGamer;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.round.FrozenFloorRound;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.player.HoeHoeHoeGamer;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.round.HoeHoeHoeRound;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.player.MinecartRacingGamer;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.round.MinecartRacingRound;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.player.PigFishingGamer;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.round.PigFishingRound;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.round.PunchTheBatsRound;
import ro.fr33styler.arcade.game.partygames.round.trampolino.round.TrampolinoRound;
import ro.fr33styler.arcade.game.partygames.round.volcano.round.VolcanoRound;
import ro.fr33styler.arcade.game.partygames.shared.parkour.player.ParkourGamer;
import ro.fr33styler.arcade.game.partygames.shared.parkour.round.ParkourRound;

import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.Vehicle;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.event.vehicle.VehicleExitEvent;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class PartyGamesListener extends GameListener {
   private final PartyGamesManager partyGamesManager;
   private static final BlockFace[] HORIZONTAL_FACES = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};

   public PartyGamesListener(PartyGamesManager manager22) {
      super(manager22);
      this.partyGamesManager = manager22;
   }

   @EventHandler
   public void onSpectatorOrBoundaryMove(PlayerMoveEvent event) {
      Location location = event.getFrom();
      Location location2 = event.getTo();
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && location2 != null && !Locations.isSameBlock(location, location2)) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGamer.isSpectator()) {
            PartyRound partyRound = partyGamesGame.getCurrentRound();
            if (partyRound == null) {
               if (Locations.distanceSquared(partyGamesGame.getMap().getTopLobby(), location2) >= 3600.0) {
                  player.setFlying(true);
                  event.setTo(partyGamesGame.getMap().getTopLobby());
               }
            } else if (!partyRound.getRoundMap().getPlayZone().contains(location2)) {
               player.setFlying(true);
               event.setTo(partyRound.getRoundMap().getSpectator());
            }
         } else if (partyGamesGame.isRoundStarting() && partyGamesGame.isGameEnding()) {
            event.setTo(location);
         } else if (partyGamesGame.isRoundEnding() && !partyGamesGame.getCurrentRound().getRoundMap().getPlayZone().contains(location2)) {
            event.setTo(location);
         }
      }
   }

   @EventHandler
   public void onAnimalSlaughterEntityDeath(EntityDeathEvent event) {
      for (PartyGamesGame partyGamesGame : this.partyGamesManager.getSessions().getGames().values()) {
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof AnimalSlaughterRound var4 && var4.getSpawnedAnimals().remove(event.getEntity().getUniqueId()) != null) {
            event.getDrops().clear();
            event.setDroppedExp(0);
            break;
         }
      }
   }

   @EventHandler
   public void onAnimalSlaughterDamage(EntityDamageByEntityEvent event) {
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getDamager(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof AnimalSlaughterRound var4) {
            Player player = partyGamesGamer.toPlayer();
            if (player.getInventory().getHeldItemSlot() == 0) {
               LivingEntity livingEntity = (LivingEntity)var4.getSpawnedAnimals().get(event.getEntity().getUniqueId());
               if (livingEntity != null && livingEntity.getCustomName() != null && livingEntity.getNoDamageTicks() == 0) {
                  event.setDamage(1.0);
                  if (livingEntity.getCustomName().equals("§c-50%")) {
                     partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() / 2);
                     event.setDamage(3.0);
                  }

                  if (livingEntity.getHealth() <= event.getDamage()) {
                     if (livingEntity.getCustomName().equals("§a+1")) {
                        partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 1);
                     } else if (livingEntity.getCustomName().equals("§a+3")) {
                        partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 3);
                     } else if (livingEntity.getCustomName().equals("§a+5")) {
                        partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 5);
                     }

                     partyGamesGamer.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
                     livingEntity.getWorld().playEffect(livingEntity.getLocation(), Effect.STEP_SOUND, Material.REDSTONE_BLOCK);
                  }
               } else {
                  event.setCancelled(true);
               }
            } else {
               event.setDamage(0.0);
            }
         }
      }
   }

   @EventHandler
   public void onAvalancheDamage(EntityDamageEvent event) {
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getEntity(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof AvalancheRound) {
            event.setDamage(0.0);
         }
      }
   }

   @EventHandler
   public void onFrozenFloorDamage(EntityDamageEvent event) {
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getEntity(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator() && event.getCause() != DamageCause.PROJECTILE) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof FrozenFloorRound) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onFrozenFloorInteract(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof FrozenFloorRound) {
            FrozenFloorGamer frozenFloorGamer = (FrozenFloorGamer)partyGamesGamer.getGamer();
            if (System.currentTimeMillis() - frozenFloorGamer.getLastShotTimestamp() >= 150L) {
               frozenFloorGamer.setShots(frozenFloorGamer.getShots() + 1);
               frozenFloorGamer.setLastShotTimestamp(System.currentTimeMillis());
            } else {
               event.setCancelled(true);
            }

            ItemStack mainHand = VersionAdapters.get().getMainHandItem(partyGamesGame.getEngine().getPlatform(), player);
            if (mainHand != null) {
               mainHand.setAmount(16);
               VersionAdapters.get().setMainHandItem(partyGamesGame.getEngine().getPlatform(), player, mainHand);
            }
         }
      }
   }

   @EventHandler
   public void onFrozenFloorSnowballHit(EntityDamageByEntityEvent event) {
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getEntity(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator() && event.getCause() == DamageCause.PROJECTILE) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof FrozenFloorRound && ((Snowball)event.getDamager()).getShooter() instanceof Player var4) {
            PartyGamesGamer partyGamesGamer2 = this.getActiveGamer(var4, PartyGamesGamer.class);
            if (partyGamesGamer2 == null) {
               event.setCancelled(true);
            } else {
               event.setDamage(0.02);
               partyGamesGamer.toPlayer().setHealth(20.0);
               partyGamesGamer.toPlayer().setVelocity(event.getDamager().getVelocity().normalize().setY(0.3));
               ((FrozenFloorGamer)partyGamesGamer.getGamer()).setGamer(partyGamesGamer2);
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onFrozenFloorMove(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator() && location != null) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof FrozenFloorRound var6 && !Locations.isSameBlock(event.getFrom(), location) && !var6.getRoundMap().getPlayZone().contains(location)) {
            event.setTo(var6.getRoundMap().getSpectator());
            partyGamesGamer.setTemporarySpectator(true);
            FrozenFloorGamer frozenFloorGamer = (FrozenFloorGamer)partyGamesGamer.getGamer();
            if (frozenFloorGamer.getLastAttacker() != null) {
               frozenFloorGamer.getLastAttacker().playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
            }

            for (PartyGamesGamer partyGamesGamer2 : partyGamesGame.getGamers()) {
               if (!partyGamesGamer2.isSpectator()) {
                  partyGamesGamer2.getGamer().setScore(partyGamesGamer2.getGamer().getScore() + 1);
               }
            }

            if (partyGamesGame.getGamers().getAliveCount() <= 1) {
               var6.finishRound();
            }
         }
      }
   }

   @EventHandler
   public void onHoeHoeHoeInteract(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator() && event.getAction() == Action.RIGHT_CLICK_BLOCK) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         Block block = event.getClickedBlock();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof HoeHoeHoeRound var6 && block != null && player.getInventory().getHeldItemSlot() == 0) {
            HoeHoeHoeGamer hoeHoeHoeGamer = (HoeHoeHoeGamer)partyGamesGamer.getGamer();
            if (var6.getRoundMap().getFloorZone().contains(block) && !Materials.isWool(block.getType())) {
               if (partyGamesGamer.getGamer().getScore() > 0) {
                  boolean flag = true;

                  for (BlockFace blockFace : HORIZONTAL_FACES) {
                     Block block2 = block.getRelative(blockFace);
                     if (VersionAdapters.get().readColoredBlock(block2, ColoredBlockType.WOOL) == hoeHoeHoeGamer.getTeamColor().toArcadeColor()) {
                        flag = false;
                        break;
                     }
                  }

                  if (flag) {
                     partyGamesGamer.sendMessage(partyGamesGame.getMessages().getHoeHoeHoeYourOnly());
                     return;
                  }
               }

               hoeHoeHoeGamer.setScore(hoeHoeHoeGamer.getScore() + 1);
               partyGamesGame.getRollbackQueue().add(block.getState());
               VersionAdapters.get().setColoredBlock(partyGamesGame.getEngine().getPlatform(), block, ColoredBlockType.WOOL, hoeHoeHoeGamer.getTeamColor().toArcadeColor());
               Location location = block.getLocation().add(0.5, 0.9, 0.5);
               VersionAdapters.get().spawnParticle(player, ArcadeParticle.CLOUD, location, 3, 0.1, 0.1, 0.1, 0.0);
               VersionAdapters.get().spawnParticle(player, ArcadeParticle.SMOKE_LARGE, location, 3, 0.1, 0.1, 0.1, 0.0);
            }
         }
      }
   }

   @EventHandler
   public void onMinecartDestroy(VehicleDestroyEvent event) {
      for (PartyGamesGame partyGamesGame : this.partyGamesManager.getSessions().getGames().values()) {
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof MinecartRacingRound var4 && var4.getMinecarts().contains(event.getVehicle())) {
            event.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void onMinecartExit(VehicleExitEvent event) {
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getExited(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof MinecartRacingRound) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onMinecartArrowHit(ProjectileHitEvent event) {
      if (event.getEntityType() == EntityType.ARROW) {
         Projectile projectile = event.getEntity();
         if (projectile.getShooter() instanceof Player var3) {
            Block block = VersionAdapters.get().getProjectileHitBlock(event);
            PartyGamesGamer partyGamesGamer = this.getActiveGamer(var3, PartyGamesGamer.class);
            if (partyGamesGamer == null || partyGamesGamer.isSpectator() || block == null) {
               return;
            }

            PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
            if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof MinecartRacingRound var7 && var7.getRoundMap().getBreakZone().contains(block)) {
               projectile.remove();
               if (Materials.isWool(block.getType())) {
                  ArcadeColor blockColor = VersionAdapters.get().readColoredBlock(block, ColoredBlockType.WOOL);
                  for (PartyGamesGamer partyGamesGamer2 : partyGamesGame.getGamers()) {
                     if (!partyGamesGamer2.isSpectator()) {
                        MinecartRacingGamer minecartRacingGamer = (MinecartRacingGamer)partyGamesGamer2.getGamer();
                        if (minecartRacingGamer.getMinecartRacingLane().getColor().toArcadeColor() == blockColor) {
                           partyGamesGamer2.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
                           minecartRacingGamer.setSpeed(minecartRacingGamer.getSpeed() + partyGamesGame.getSettings().getMinecartRacingSpeed());
                           break;
                        }
                     }
                  }

                  partyGamesGame.getRollbackQueue().add(block.getState());
                  block.getWorld().playEffect(block.getLocation(), Effect.STEP_SOUND, block.getType());
                  block.setType(Material.AIR);
               }
            }
         }
      }
   }

   @EventHandler
   public void onMinecartMove(VehicleMoveEvent event) {
      Location location = event.getTo();
      Vehicle vehicle = event.getVehicle();
      Entity passenger = VersionAdapters.get().getSingleVehiclePassenger(vehicle);
      if (!Locations.isSameBlock(event.getFrom(), location) && passenger instanceof Player) {
         PartyGamesGamer partyGamesGamer = this.getActiveGamer(passenger, PartyGamesGamer.class);
         if (partyGamesGamer == null || partyGamesGamer.isSpectator()) {
            return;
         }

         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof MinecartRacingRound var6 && var6.getRoundMap().getFinishZone().contains(location)) {
            var6.finishRound();
         }
      }
   }

   private int countFinishedPlayers(PartyGamesGame partyGamesGame) {
      int index = 0;

      for (PartyGamesGamer partyGamesGamer : partyGamesGame.getGamers()) {
         if (partyGamesGamer.isSpectator() && partyGamesGamer.getSpectatorOptions().isTemporary()) {
            index++;
         }
      }

      return index;
   }

   @EventHandler
   public void onParkourMove(PlayerMoveEvent event) {
      Location location = event.getTo();
      if (location != null && !Locations.isSameBlock(event.getFrom(), location)) {
         Player player = event.getPlayer();
         PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
         if (partyGamesGamer == null || partyGamesGamer.isSpectator()) {
            return;
         }

         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof ParkourRound var6) {
            ParkourGamer parkourGamer = (ParkourGamer)partyGamesGamer.getGamer();
            double doubleVal = Locations.distanceSquared(var6.getRoundMap().getSpawn(), var6.getRoundMap().getFinishZone().getMin());
            parkourGamer.setScore((int)(Locations.distanceSquared(player.getLocation(), var6.getRoundMap().getSpawn()) / doubleVal * 100.0));
            if (var6.getRoundMap().getPlayZone().contains(location) && !location.getBlock().isLiquid()) {
               if (var6.getRoundMap().getCheckpointZone().contains(location)) {
                  if (parkourGamer.getLocation() == var6.getRoundMap().getSpawn()) {
                     partyGamesGamer.playSound(ArcadeSound.UI_BUTTON_CLICK, 1.0F, 1.0F);
                     parkourGamer.setLocation(player.getLocation());
                     partyGamesGamer.sendMessage(partyGamesGame.getMessages().getParkourCheckpoint());
                  }
               } else if (var6.getRoundMap().getFinishZone().contains(location)) {
                  partyGamesGamer.setTemporarySpectator(true);
                  partyGamesGamer.sendTitle("", "", 0, 0, 0);
                  parkourGamer.setScore(100);
                  parkourGamer.setFinishRank(parkourGamer.getFinishRank() + 1);
                  int index = this.countFinishedPlayers(partyGamesGame);
                  if (index == partyGamesGame.getStandings().size()) {
                     var6.finishRound();
                  } else if (partyGamesGame.getRoundTicks() > 10 && partyGamesGame.getGamers().size() > 3 && index == 3) {
                     partyGamesGame.setRoundTicks(10);
                  }

                  partyGamesGamer.playSound(ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
                  JavaPlugin javaPlugin = partyGamesGame.getManager().getEngine().getPlugin();

                  for (PartyGamesGamer partyGamesGamer2 : partyGamesGame.getGamers()) {
                     partyGamesGamer2.sendMessage(partyGamesGame.getMessages().getParkourFinished(), partyGamesGamer);
                     if (!partyGamesGamer2.isSpectator()) {
                        PlayerVisibility.syncVisibility(javaPlugin, partyGamesGamer2.toPlayer(), partyGamesGame.getGamers(), partyGamesGame.getGamers());
                     }
                  }
               }
            } else {
               event.setTo(parkourGamer.getLocation());
               player.setFireTicks(0);
            }
         }
      }
   }

   @EventHandler
   public void onPigFishingDamage(EntityDamageEvent event) {
      for (PartyGamesGame partyGamesGame : this.partyGamesManager.getSessions().getGames().values()) {
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof PigFishingRound var4 && var4.getPigs().contains(event.getEntity())) {
            event.setDamage(0.0);
            break;
         }
      }
   }

   @EventHandler
   public void onLegacyPigFishingDamage(EntityDamageByEntityEvent event) {
      if (!VersionAdapters.get().isLegacyPigFishingGuard()) {
         return;
      }

      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getDamager(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof PigFishingRound var4 && !var4.getPigs().contains(event.getEntity())) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onPigFishingMove(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof PigFishingRound) {
            Location location = event.getTo();
            if (location != null && !Locations.isSameBlock(event.getFrom(), location)) {
               PigFishingGamer pigFishingGamer = (PigFishingGamer)partyGamesGamer.getGamer();
               if (!pigFishingGamer.getPigFishingLane().getSafeZone().contains(location)) {
                  partyGamesGamer.teleport(pigFishingGamer.getPigFishingLane().getSpawn());
               }
            }
         }
      }
   }

   @EventHandler
   public void onPunchTheBatsDoubleJump(PlayerToggleFlightEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof PunchTheBatsRound) {
            event.setCancelled(true);
            player.setAllowFlight(false);
            player.setFlying(false);
            player.setVelocity(player.getLocation().getDirection().multiply(1.3).setY(1));
            VersionAdapters.get().playSound(player, ArcadeSound.ENDER_DRAGON_FLAP, 1.0F, 1.0F);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onPunchTheBatsMove(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator() && event.getTo() != null) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof PunchTheBatsRound) {
            Block block = event.getFrom().getBlock().getRelative(BlockFace.DOWN);
            Block block2 = event.getTo().getBlock().getRelative(BlockFace.DOWN);
            if (!block.isEmpty() && block2.isEmpty()) {
               player.setAllowFlight(true);
            }
         }
      }
   }

   @EventHandler
   public void onPunchTheBatsHit(EntityDamageByEntityEvent event) {
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(event.getDamager(), PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof PunchTheBatsRound var4) {
            Entity entity = event.getEntity();
            if (var4.getBats().remove(entity)) {
               event.setDamage(20.0);
               if (partyGamesGame.getMessages().getPunchTheBatsBat().equals(entity.getCustomName())) {
                  partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 1);
               } else if (partyGamesGame.getMessages().getPunchTheBatsBonusBat().equals(entity.getCustomName())) {
                  partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 5);
               }

               entity.setCustomName(partyGamesGame.getMessages().getPunchTheBatsKilled());
               if (var4.getBats().size() <= 40) {
                  var4.spawnBats();
               }
            }
         }
      }
   }

   private void handleTrampolinoMarkerCollect(Entity marker, PartyGamesGamer partyGamesGamer, TrampolinoRound trampolinoRound) {
      Player player = partyGamesGamer.toPlayer();
      String text = VersionAdapters.get().getTrampolinoMarkerLabel(marker);
      if (text != null) {
         switch (text) {
            case "BOOSTER":
               player.setVelocity(new Vector(0, 3, 0));
               break;
            case "§a+1":
               partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 1);
               break;
            case "§a+3":
               partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 3);
               break;
            case "§c+10":
               partyGamesGamer.getGamer().setScore(partyGamesGamer.getGamer().getScore() + 10);
         }

         VersionAdapters.get().removeTrampolinoMarker(marker);
         partyGamesGamer.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (partyGamesGamer.getGamer().getScore() >= partyGamesGamer.getGame().getSettings().getTrampolinoScoreToWin()) {
            trampolinoRound.finishRound();
         } else {
            trampolinoRound.spawnMarker(text);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onTrampolinoMove(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         Location location = event.getTo();
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof TrampolinoRound var6 && location != null && !Locations.isSameBlock(event.getFrom(), location)) {
            if (var6.getRoundMap().getPlayZone().contains(location)) {
               Block block = location.getBlock();
               Block block2 = block.getRelative(BlockFace.UP);
               Entity marker = var6.getMarkers().remove(block);
               if (marker != null) {
                  this.handleTrampolinoMarkerCollect(marker, partyGamesGamer, var6);
               } else {
                  Entity marker2 = var6.getMarkers().remove(block2);
                  if (marker2 != null) {
                     this.handleTrampolinoMarkerCollect(marker2, partyGamesGamer, var6);
                  }
               }

               Block block3 = location.getBlock().getRelative(BlockFace.DOWN);
               if (var6.getRoundMap().getFloorZone().contains(block3)) {
                  Vector vector = player.getEyeLocation().getDirection();
                  vector.setY(1.27);
                  player.setVelocity(vector);
               }
            } else {
               event.setTo(var6.getRoundMap().getSpawn());
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onVolcanoMove(PlayerMoveEvent event) {
      Player player = event.getPlayer();
      PartyGamesGamer partyGamesGamer = this.getActiveGamer(player, PartyGamesGamer.class);
      if (partyGamesGamer != null && !partyGamesGamer.isSpectator()) {
         Location location = event.getTo();
         PartyGamesGame partyGamesGame = partyGamesGamer.getGame();
         if (partyGamesGame.isRoundEnding() && partyGamesGame.getCurrentRound() instanceof VolcanoRound var6 && location != null && !Locations.isSameBlock(event.getFrom(), location)) {
            if (var6.getRoundMap().getPlayZone().contains(location)) {
               Block block = location.getBlock().getRelative(BlockFace.DOWN);
               if (var6.getRoundMap().getFloorZone().contains(block) && var6.getIntactFloorBlocks().remove(block)) {
                  var6.getFallingFloorBlocks().put(block, 13);
               }
            } else {
               event.setTo(var6.getRoundMap().getSpectator());
               partyGamesGamer.setTemporarySpectator(true);

               for (PartyGamesGamer partyGamesGamer2 : partyGamesGame.getGamers()) {
                  if (!partyGamesGamer2.isSpectator()) {
                     partyGamesGamer2.getGamer().setScore(partyGamesGamer2.getGamer().getScore() + 1);
                  }
               }

               if (partyGamesGame.getGamers().getAliveCount() <= 1) {
                  var6.finishRound();
               }
            }
         }
      }
   }
}
