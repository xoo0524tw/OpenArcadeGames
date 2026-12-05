package ro.fr33styler.arcade.game.miniwalls.listener;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.item.material.Materials;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.world.block.BlockFloodFill;
import ro.fr33styler.arcade.engine.world.block.physics.BlockPhysics;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.phase.MiniWallsStage;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.support.random.Randoms;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.UUID;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType.SlotType;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class MiniWallsListener extends GameListener {
   private final MiniWallsManager miniWallsManager;

   public MiniWallsListener(MiniWallsManager manager22) {
      super(manager22);
      this.miniWallsManager = manager22;
      VersionAdapters.get().registerItemPickupListener(manager22.getEngine().getPlugin(), this::onItemPickup);
   }

   @EventHandler
   public void onItemSpawn(ItemSpawnEvent event) {
      Item item = event.getEntity();

      for (MiniWallsGame miniWallsGame : this.miniWallsManager.getSessions().getGames().values()) {
         if (miniWallsGame.getMap().getPlayZone().contains(event.getLocation())) {
            Material material = item.getItemStack().getType();
            if (!miniWallsGame.getSettings().isDropAllItems() && (!material.isBlock() || miniWallsGame.getSettings().getItemDropBlacklist().contains(material))) {
               event.setCancelled(true);
               break;
            }

            item.setItemStack(VersionAdapters.get().createColoredItemStack(ColoredBlockType.WOOL, ArcadeColor.WHITE, 1));
            miniWallsGame.getTrackedEntities().add(item);
            break;
         }
      }
   }

   @EventHandler
   public void onEntityDeath(EntityDeathEvent event) {
      for (MiniWallsGame miniWallsGame : this.miniWallsManager.getSessions().getGames().values()) {
         if (miniWallsGame.getTrackedEntities().remove(event.getEntity())) {
            event.getDrops().clear();
            event.setDroppedExp(0);
         }
      }
   }

   @EventHandler
   public void onInventoryClick(InventoryClickEvent event) {
      if (event.getWhoClicked().getInventory() != event.getClickedInventory()) {
         MiniWallsGamer miniWallsGamer = this.getActiveGamer(event.getWhoClicked(), MiniWallsGamer.class);
         if (miniWallsGamer != null && !miniWallsGamer.isSpectator()) {
            if (event.getSlot() == 8 || event.getSlotType() == SlotType.ARMOR) {
               event.setCancelled(true);
            }
         }
      }
   }

   private boolean onItemPickup(Player player, Item item) {
      MiniWallsGamer miniWallsGamer = this.getActiveGamer(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.isSpectator()) {
         ItemStack item2 = item.getItemStack();
         if (Materials.isWool(item2.getType())) {
            ItemStack teamWool = miniWallsGamer.getTeamContext().getTeamSettings().getColor().createWoolItemStack(item2.getAmount());
            this.miniWallsManager.getEngine().getPlatform().sendCollectItemAnimation(player, item);
            VersionAdapters.get().playSound(item.getWorld(), item.getLocation(), ArcadeSound.ITEM_PICKUP, 1.0F, Randoms.current().nextFloat(1.5F, 2.0F));
            if (player.getInventory().addItem(new ItemStack[]{teamWool}).isEmpty()) {
               miniWallsGamer.getGame().getTrackedEntities().remove(item);
               item.remove();
            }
         }
         return true;
      }
      return false;
   }

   @EventHandler
   public void onPlayerDropItem(PlayerDropItemEvent event) {
      MiniWallsGamer miniWallsGamer = this.getActiveGamer(event.getPlayer(), MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.isSpectator()) {
         ItemStack item = event.getItemDrop().getItemStack();
         if (!VersionAdapters.get().isColoredItemStack(item, ColoredBlockType.WOOL, miniWallsGamer.getTeamContext().getTeamSettings().getColor().toArcadeColor())) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onEntityDamage(EntityDamageEvent event) {
      if (event.getEntityType() == EntityType.WITHER && event.getCause() != DamageCause.ENTITY_ATTACK) {
         for (MiniWallsGame miniWallsGame : this.miniWallsManager.getSessions().getGames().values()) {
            for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
               if (event.getEntity() == miniWallsTeamContext.getWither()) {
                  event.setCancelled(true);
                  return;
               }
            }
         }
      } else {
         MiniWallsGamer miniWallsGamer = this.getActiveGamer(event.getEntity(), MiniWallsGamer.class);
         if (miniWallsGamer == null || miniWallsGamer.isSpectator()) {
            return;
         }

         MiniWallsGame miniWallsGame2 = miniWallsGamer.getGame();
         Player player = miniWallsGamer.toPlayer();
         if (event.getCause() == DamageCause.FALL) {
            if (player.getHealth() <= event.getFinalDamage()) {
               for (MiniWallsGamer miniWallsGamer2 : miniWallsGame2.getGamers()) {
                  if (miniWallsGamer == miniWallsGamer2) {
                     miniWallsGamer2.sendMessage(this.miniWallsManager.getMessages().getPlayerFellYou());
                  } else {
                     miniWallsGamer2.sendMessage(this.miniWallsManager.getMessages().getPlayerFell(), miniWallsGamer);
                  }
               }

               miniWallsGamer.handleDeath();
               event.setCancelled(true);
            }
         } else if (player.getHealth() <= event.getFinalDamage()) {
            for (MiniWallsGamer miniWallsGamer3 : miniWallsGame2.getGamers()) {
               if (miniWallsGamer == miniWallsGamer3) {
                  miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerDiedYou());
               } else {
                  miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerDied(), miniWallsGamer);
               }
            }

            miniWallsGamer.handleDeath();
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onLegacyWitherArrowDamage(EntityDamageByEntityEvent event) {
      if (!VersionAdapters.get().isLegacyMiniWallsWitherArrowGuard()) {
         return;
      }

      if (event.getDamager() instanceof Projectile var2 && var2.getShooter() instanceof Player var3) {
         MiniWallsGamer miniWallsGamer = this.getActiveGamer(var3, MiniWallsGamer.class);
         if (miniWallsGamer == null || miniWallsGamer.isSpectator()) {
            return;
         }

         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.getTrackedEntities().remove(var2)) {
            if (event.getEntity().getType() == EntityType.WITHER) {
               miniWallsGamer.playSound(ArcadeSound.VILLAGER_NO, 1.0F, 1.0F);
               miniWallsGamer.sendMessage(this.miniWallsManager.getMessages().getWitherDamageByArrow());
               event.setCancelled(true);
            }

            var2.remove();
         }
      }
   }

   @EventHandler
   public void onProjectileHit(ProjectileHitEvent event) {
      Projectile projectile = event.getEntity();
      if (projectile.getShooter() instanceof Player var3) {
         MiniWallsGamer miniWallsGamer = this.getActiveGamer(var3, MiniWallsGamer.class);
         if (miniWallsGamer == null || miniWallsGamer.isSpectator()) {
            return;
         }

         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.getTrackedEntities().remove(projectile)) {
            Entity hitEntity = VersionAdapters.get().getProjectileHitEntity(event);
            Block hitBlock = VersionAdapters.get().getProjectileHitBlock(event);
            if (hitEntity != null && hitEntity.getType() == EntityType.WITHER) {
               miniWallsGamer.playSound(ArcadeSound.VILLAGER_NO, 1.0F, 1.0F);
               miniWallsGamer.sendMessage(this.miniWallsManager.getMessages().getWitherDamageByArrow());
            } else if (hitBlock != null && Materials.isWool(hitBlock.getType())) {
               Location location = hitBlock.getLocation();
               BlockFloodFill.forEachInRadius(2, location.getBlock(), block -> {
                  if (Materials.isWool(block.getType())) {
                     if (miniWallsGame.getMiniWallsStage() != MiniWallsStage.WALLS_FALL || !miniWallsGame.isWallBlock(block, 2, true)) {
                        if (miniWallsGame.getMiniWallsStage() != MiniWallsStage.DEATH_MATCH) {
                           Location location2 = block.getLocation();

                           for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
                              Location location3 = miniWallsTeamContext.getTeamSettings().getSpawn();
                              if (miniWallsTeamContext.isWitherAlive() && miniWallsTeamContext.getWither().getLocation().distanceSquared(location2) <= 24.0) {
                                 return;
                              }

                              if (miniWallsTeamContext.isTeamAlive() && block.getY() == location3.getBlockY() - 1 && location3.distanceSquared(location2) <= 64.0) {
                                 return;
                              }
                           }
                        }

                        miniWallsGame.getRollbackQueue().add(block.getState());
                        location.getWorld().playEffect(block.getLocation(), Effect.STEP_SOUND, block.getType());
                        block.setType(Material.AIR);
                     }
                  }
               });
            }

            projectile.remove();
         }
      }
   }

   @EventHandler
   public void onArenaBlockBreak(BlockBreakEvent event) {
      Player player = event.getPlayer();
      MiniWallsGamer miniWallsGamer = this.getActiveGamer(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.isSpectator()) {
         Block block = event.getBlock();
         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.getMap().getPlayZone().contains(block)) {
            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.WALLS_FALL && miniWallsGame.isWallBlock(block, 2, true)) {
               player.sendMessage(this.miniWallsManager.getMessages().getBlockBreakWall());
               event.setCancelled(true);
               return;
            }

            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH) {
               miniWallsGame.getPlacedWoolBlocks().remove(block);
            } else {
               for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
                  Location location = miniWallsTeamContext.getTeamSettings().getSpawn();
                  Location location2 = block.getLocation();
                  if (miniWallsTeamContext.isWitherAlive() && miniWallsTeamContext.getWither().getLocation().distanceSquared(location2) <= miniWallsGame.getSettings().getMiniWitherProtection()) {
                     event.setCancelled(true);
                     player.sendMessage(miniWallsGame.getMessages().getBlockBreakMiniWither());
                     return;
                  }

                  if (miniWallsTeamContext.isTeamAlive() && block.getY() == location.getBlockY() - 1 && location.distanceSquared(location2) <= 64.0) {
                     event.setCancelled(true);
                     player.sendMessage(miniWallsGame.getMessages().getBlockBreakGeneric());
                     return;
                  }
               }
            }

            BlockPhysics.forEachDependent(block, block2 -> {
               miniWallsGame.getRollbackQueue().add(block2.getState());
               if (block2 != block) {
                  block.setType(Material.AIR);
               }

               miniWallsGame.getBlockDistanceIndex().remove(block2);
            });
         } else {
            event.setCancelled(true);
            player.sendMessage(this.miniWallsManager.getMessages().getBlockBreakGeneric());
         }
      }
   }

   @EventHandler
   public void onBlockPlace(BlockPlaceEvent event) {
      Player player = event.getPlayer();
      MiniWallsGamer miniWallsGamer = this.getActiveGamer(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.isSpectator()) {
         Block block = event.getBlock();
         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.getMap().getPlayZone().contains(block)) {
            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.WALLS_FALL && miniWallsGame.isWallBlock(block, 2, true)) {
               player.sendMessage(miniWallsGame.getMessages().getBlockPlaceWall());
               event.setCancelled(true);
               return;
            }

            if (miniWallsGame.getMiniWallsStage() != MiniWallsStage.DEATH_MATCH) {
               for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
                  if (miniWallsTeamContext.isWitherAlive() && miniWallsTeamContext.getWither().getLocation().distanceSquared(block.getLocation()) <= miniWallsGame.getSettings().getMiniWitherProtection()) {
                     event.setCancelled(true);
                     player.sendMessage(this.miniWallsManager.getMessages().getBlockPlaceMiniWither());
                     return;
                  }
               }
            }

            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH && miniWallsGame.getBlockDistanceIndex().isBeyondFarthest(event.getBlockPlaced())) {
               miniWallsGame.getPlacedWoolBlocks().put(event.getBlockPlaced(), 3);
            } else {
               miniWallsGame.getBlockDistanceIndex().add(event.getBlockPlaced());
            }

            miniWallsGame.getRollbackQueue().add(event.getBlockReplacedState());
         } else {
            event.setCancelled(true);
            player.sendMessage(this.miniWallsManager.getMessages().getBlockPlaceGeneric());
         }
      }
   }

   @EventHandler
   public void onBlockFromTo(BlockFromToEvent event) {
      if (event.getBlock().isLiquid()) {
         for (MiniWallsGame miniWallsGame : this.miniWallsManager.getSessions().getGames().values()) {
            if (miniWallsGame.getMap().getPlayZone().contains(event.getBlock())) {
               Block block = event.getToBlock();
               if (miniWallsGame.getMap().getPlayZone().contains(block) && !miniWallsGame.getBlockDistanceIndex().isBeyondFarthest(block)) {
                  miniWallsGame.getBlockDistanceIndex().add(block);
                  miniWallsGame.getRollbackQueue().add(block.getState());
               } else {
                  event.setCancelled(true);
               }
               break;
            }
         }
      }
   }

   @EventHandler
   public void onExplosionPrime(ExplosionPrimeEvent event) {
      if (event.getEntityType() == EntityType.WITHER_SKULL) {
         WitherSkull witherSkull = (WitherSkull)event.getEntity();
         if (witherSkull.getShooter() instanceof Wither var3) {
            event.setCancelled(true);

            for (MiniWallsGame miniWallsGame : this.miniWallsManager.getSessions().getGames().values()) {
               for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
                  if (miniWallsTeamContext.getWither() == var3) {
                     Location location = witherSkull.getLocation();
                     VersionAdapters.get().playSound(location.getWorld(), location, ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);

                     for (MiniWallsGamer miniWallsGamer : miniWallsGame.getGamers()) {
                        Player player = miniWallsGamer.toPlayer();
                        VersionAdapters.get().spawnParticle(player, ArcadeParticle.EXPLOSION_LARGE, location, 1, 0.2, 0.2, 0.2, 0.0);
                        if (!miniWallsGamer.isSpectator() && miniWallsGamer.getTeamContext() != miniWallsTeamContext) {
                           double doubleVal = player.getLocation().distanceSquared(location);
                           if (doubleVal <= 10.0) {
                              Vector vector = player.getLocation().subtract(location).toVector().normalize();
                              vector.setY(vector.getY() * miniWallsGame.getSettings().getMiniWitherSkullYMultiplier());
                              vector.setX(vector.getX() * miniWallsGame.getSettings().getMiniWitherSkullXzMultiplier());
                              vector.setZ(vector.getZ() * miniWallsGame.getSettings().getMiniWitherSkullXzMultiplier());
                              player.setVelocity(vector);
                              if (player.getHealth() > 3.5) {
                                 player.damage(3.5);
                              } else {
                                 MiniWallsGamer miniWallsGamer2 = miniWallsGamer.getLastDamager();
                                 if (miniWallsGamer2 == null) {
                                    for (MiniWallsGamer miniWallsGamer3 : miniWallsGame.getGamers()) {
                                       if (miniWallsGamer == miniWallsGamer3) {
                                          miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getWitherKilledYou(), miniWallsTeamContext);
                                       } else {
                                          Context context = Contexts.withVariables(
                                             miniWallsGamer, text -> text.equals("player_color") ? miniWallsGamer.getTeamContext().getTeamSettings().getColor().getChatColor().toString() : miniWallsTeamContext.getVariable(text)
                                          );
                                          miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getWitherKilledPlayer(), context);
                                       }
                                    }
                                 } else {
                                    for (MiniWallsGamer miniWallsGamer4 : miniWallsGame.getGamers()) {
                                       Context context2 = Contexts.withVariables(miniWallsTeamContext, text2 -> {
                                          return switch (text2) {
                                             case "player" -> miniWallsGamer.getName();
                                             case "player_color" -> miniWallsGamer.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                                             case "damager" -> miniWallsGamer2.getName();
                                             case "damager_color" -> miniWallsGamer2.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                                             default -> null;
                                          };
                                       });
                                       if (miniWallsGamer == miniWallsGamer4) {
                                          miniWallsGamer4.sendMessage(this.miniWallsManager.getMessages().getWitherKilledYouWithHelp(), context2);
                                       } else {
                                          miniWallsGamer4.sendMessage(this.miniWallsManager.getMessages().getWitherKilledPlayerWithHelp(), context2);
                                       }
                                    }
                                 }

                                 miniWallsGamer.handleDeath();
                              }
                           }
                        }
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onEntityShootBow(EntityShootBowEvent event) {
      MiniWallsGamer miniWallsGamer = this.getActiveGamer(event.getEntity(), MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.isSpectator()) {
         miniWallsGamer.setArrowCooldownTicks(miniWallsGamer.getSelectedKit().getArrowRegenSeconds() * 20);
         event.setProjectile(this.miniWallsManager.getMiniWallsEntityFactory().spawnArrow(miniWallsGamer.toPlayer(), miniWallsGamer.getTeamContext().getTeamSettings().getColor().getColor(), event.getProjectile().getVelocity(), entity -> {
            MiniWallsGamer miniWallsGamer2 = (MiniWallsGamer)miniWallsGamer.getGame().getGamers().a(entity);
            return miniWallsGamer2 != null && !miniWallsGamer2.isSpectator() && miniWallsGamer2.getTeamContext() != miniWallsGamer.getTeamContext();
         }));
         miniWallsGamer.getGame().getTrackedEntities().add(event.getProjectile());
         miniWallsGamer.setArrowsShot(miniWallsGamer.getArrowsShot() + 1);
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent event) {
      Location location = event.getFrom();
      Location location2 = event.getTo();
      Player player = event.getPlayer();
      MiniWallsGamer miniWallsGamer = this.getActiveGamer(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && location2 != null && !Locations.isSameBlock(location, location2)) {
         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (!miniWallsGame.getMap().getPlayZone().contains(location2)) {
            if (miniWallsGamer.isSpectator()) {
               player.setFlying(true);
               event.setTo(miniWallsGame.getMap().getSpectator());
            } else if (miniWallsGame.getPhase() == miniWallsGame.getPhaseLifecycle().getPlaying()) {
               if (location2.getBlockY() < miniWallsGame.getMap().getPlayZone().getMin().getBlockY()) {
                  event.setTo(miniWallsGamer.getTeamContext().getTeamSettings().getSpawn());
                  MiniWallsGamer miniWallsGamer2 = miniWallsGamer.getLastDamager();
                  Context context = Contexts.withVariables(miniWallsGamer, text -> {
                     if (text.equals("damager")) {
                        return miniWallsGamer2.getName();
                     } else {
                        return text.equals("damager_color") ? miniWallsGamer2.getTeamContext().getTeamSettings().getColor().getChatColor().toString() : null;
                     }
                  });

                  for (MiniWallsGamer miniWallsGamer3 : miniWallsGame.getGamers()) {
                     if (miniWallsGamer2 == null) {
                        if (miniWallsGamer == miniWallsGamer3) {
                           miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerFellYou());
                        } else {
                           miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerFell(), miniWallsGamer);
                        }
                     } else if (miniWallsGamer == miniWallsGamer3) {
                        miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerVoidYou(), context);
                     } else if (miniWallsGamer3 == miniWallsGamer2) {
                        miniWallsGamer3.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
                        miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerVoidByYou().render(context).concat(" §a+" + miniWallsGamer3.getSelectedKit().getKillHealAmount() + "§c❤"));
                     } else {
                        miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getPlayerVoidByPlayer(), context);
                     }
                  }

                  miniWallsGamer.handleDeath();
               } else {
                  event.setTo(event.getFrom());
               }
            }
         }
      }
   }

   @EventHandler
   public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
      if (event.getEntityType() == EntityType.WITHER) {
         Wither wither = (Wither)event.getEntity();

         for (MiniWallsGame miniWallsGame : this.miniWallsManager.getSessions().getGames().values()) {
            for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
               if (wither == miniWallsTeamContext.getWither()) {
                  MiniWallsGamer miniWallsGamer = this.getActiveGamer(event.getDamager(), MiniWallsGamer.class);
                  if (miniWallsGamer != null && !miniWallsGamer.isSpectator() && miniWallsGamer.getTeamContext() != miniWallsTeamContext) {
                     ItemStack mainHand = VersionAdapters.get().getMainHandItem(this.miniWallsManager.getEngine().getPlatform(), miniWallsGamer.toPlayer());
                     if (mainHand == null || mainHand.getType() == Material.AIR) {
                        event.setDamage(Math.min(event.getDamage(), 1.0));
                     }

                     miniWallsGamer.setWitherDamage((int)(miniWallsGamer.getWitherDamage() + event.getDamage()));
                     if (wither.getHealth() > 30.0 && wither.getHealth() - event.getDamage() <= 30.0) {
                        miniWallsTeamContext.getMembers().forEach(miniWallsGamer2 -> miniWallsGamer2.sendActionBar(this.miniWallsManager.getMessages().getWitherLowHp()));
                     }

                     if (wither.getHealth() <= event.getDamage()) {
                        wither.remove();
                        miniWallsGame.getViewers().unregister(miniWallsTeamContext.getHologram());
                        miniWallsTeamContext.setHologram((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);
                        event.setCancelled(true);
                        miniWallsGame.getDisconnectedPlayers().entrySet().removeIf(entry -> {
                           MiniWallsTeam miniWallsTeam = (MiniWallsTeam)entry.getValue();
                           boolean flag = miniWallsTeam.getTeamContext() == miniWallsTeamContext;
                           if (flag) {
                              miniWallsTeam.setLoses(1);
                              this.miniWallsManager.getSessions().getRejoinGames().remove(entry.getKey());
                              miniWallsGame.getManager().recordFinalStatistics((UUID)entry.getKey(), miniWallsTeam);
                           }

                           return flag;
                        });
                        miniWallsGamer.setWithersKilled(miniWallsGamer.getWithersKilled() + 1);

                        for (MiniWallsGamer miniWallsGamer3 : miniWallsGame.getGamers()) {
                           miniWallsGamer3.playSound(ArcadeSound.WITHER_DEATH, 1.0F, 1.0F);
                           if (miniWallsGamer3.getTeamContext() == miniWallsTeamContext) {
                              miniWallsGamer3.sendTitle(this.miniWallsManager.getMessages().getWitherDiedTitle(), this.miniWallsManager.getMessages().getWitherDiedSubtitle(), 20, 45, 20);
                           } else {
                              miniWallsGamer3.sendTitle(this.miniWallsManager.getMessages().getWitherDied(), TextRenderer.text, miniWallsTeamContext, 20, 45, 20);
                           }

                           if (miniWallsGamer3 == miniWallsGamer) {
                              miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getWitherKilledByYou(), miniWallsTeamContext);
                           } else {
                              Context context = Contexts.withVariables(miniWallsTeamContext, text -> {
                                 if (text.equals("damager")) {
                                    return miniWallsGamer.getName();
                                 } else {
                                    return text.equals("damager_color") ? miniWallsGamer.getTeamContext().getTeamSettings().getColor().getChatColor().toString() : null;
                                 }
                              });
                              miniWallsGamer3.sendMessage(this.miniWallsManager.getMessages().getWitherKilledByPlayer(), context);
                           }
                        }

                        miniWallsGame.checkWinCondition();
                     }
                  } else {
                     event.setCancelled(true);
                  }

                  return;
               }
            }
         }
      } else {
         MiniWallsGamer miniWallsGamer4 = this.getActiveGamer(event.getEntity(), MiniWallsGamer.class);
         if (miniWallsGamer4 == null || miniWallsGamer4.isSpectator()) {
            return;
         }

         MiniWallsGame miniWallsGame2 = miniWallsGamer4.getGame();
         Player player = miniWallsGamer4.toPlayer();
         double doubleVal = player.getHealth() - event.getFinalDamage();
         if (event.getDamager() instanceof Projectile var7 && var7.getShooter() instanceof Player var8) {
            MiniWallsGamer miniWallsGamer5 = this.getActiveGamer(var8, MiniWallsGamer.class);
            if (miniWallsGamer5 == null || miniWallsGamer5.isSpectator() || miniWallsGamer4.getTeamContext() == miniWallsGamer5.getTeamContext()) {
               event.setCancelled(true);
               return;
            }

            miniWallsGamer4.setLastDamager(miniWallsGamer5);
            miniWallsGamer5.setArrowsShot(miniWallsGamer5.getArrowsShot() + 1);
            if (!(doubleVal <= 0.0)) {
               Context context2 = Contexts.withVariables(miniWallsGamer4, text2 -> text2.equals("health") ? Strings.formatFixedDecimal(doubleVal, 2) : null);
               miniWallsGamer5.sendMessage(this.miniWallsManager.getMessages().getPlayerShotByYouHp(), context2);
               return;
            }

            Context context3 = Contexts.withVariables(miniWallsGamer4, text3 -> {
               return switch (text3) {
                  case "damager" -> miniWallsGamer5.getName();
                  case "damager_color" -> miniWallsGamer5.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                  case "damaged" -> miniWallsGamer4.getName();
                  case "damaged_color" -> miniWallsGamer4.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                  default -> null;
               };
            });

            for (MiniWallsGamer miniWallsGamer6 : miniWallsGame2.getGamers()) {
               if (miniWallsGamer6 == miniWallsGamer4) {
                  miniWallsGamer6.sendMessage(this.miniWallsManager.getMessages().getPlayerShotYou(), context3);
               } else if (miniWallsGamer6 == miniWallsGamer5) {
                  miniWallsGamer6.sendMessage(this.miniWallsManager.getMessages().getPlayerShotByYou().render(context3).concat(" §a+" + miniWallsGamer6.getSelectedKit().getKillHealAmount() + "§c❤"));
               } else {
                  miniWallsGamer6.sendMessage(this.miniWallsManager.getMessages().getPlayerShotByPlayer().render(context3));
               }
            }

            miniWallsGamer4.handleDeath();
         } else if (event.getDamager().getType() == EntityType.PLAYER && !miniWallsGamer4.isSpectator()) {
            MiniWallsGamer miniWallsGamer7 = this.getActiveGamer(event.getDamager(), MiniWallsGamer.class);
            if (miniWallsGamer7 == null || miniWallsGamer7.isSpectator()) {
               return;
            }

            if (miniWallsGamer4.getTeamContext() != miniWallsGamer7.getTeamContext()) {
               miniWallsGamer4.setLastDamager(miniWallsGamer7);
               if (!(doubleVal <= 0.0)) {
                  return;
               }

               miniWallsGamer7.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
               Context context4 = Contexts.withVariables(miniWallsGamer4, text4 -> {
                  return switch (text4) {
                     case "damager" -> miniWallsGamer7.getName();
                     case "damager_color" -> miniWallsGamer7.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                     case "damaged" -> miniWallsGamer4.getName();
                     case "damaged_color" -> miniWallsGamer4.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                     default -> null;
                  };
               });

               for (MiniWallsGamer miniWallsGamer8 : miniWallsGame2.getGamers()) {
                  if (miniWallsGamer8 == miniWallsGamer4) {
                     miniWallsGamer8.sendMessage(this.miniWallsManager.getMessages().getPlayerKilledYou(), context4);
                  } else if (miniWallsGamer8 == miniWallsGamer7) {
                     miniWallsGamer8.sendMessage(this.miniWallsManager.getMessages().getPlayerKilledByYou().render(context4).concat(" §a+" + miniWallsGamer8.getSelectedKit().getKillHealAmount() + "§c❤"));
                  } else {
                     miniWallsGamer8.sendMessage(this.miniWallsManager.getMessages().getPlayerKilledByPlayer(), context4);
                  }
               }

               miniWallsGamer4.handleDeath();
            }
         }

         event.setCancelled(true);
      }
   }
}
