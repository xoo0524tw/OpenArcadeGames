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
   private final MiniWallsManager manager2;

   public MiniWallsListener(MiniWallsManager manager22) {
      super(manager22);
      this.manager2 = manager22;
      VersionAdapters.get().registerItemPickupListener(manager22.getEngine().getPlugin(), this::onItemPickup);
   }

   @EventHandler
   public void a(ItemSpawnEvent event) {
      Item item = event.getEntity();

      for (MiniWallsGame miniWallsGame : this.manager2.getSessions().d().values()) {
         if (miniWallsGame.getMap().getPlayZone().a(event.getLocation())) {
            Material material = item.getItemStack().getType();
            if (!miniWallsGame.getSettings().isDropAllItems() && (!material.isBlock() || miniWallsGame.getSettings().getItemDropBlacklist().contains(material))) {
               event.setCancelled(true);
               break;
            }

            item.setItemStack(VersionAdapters.get().createColoredItemStack(ColoredBlockType.WOOL, ArcadeColor.WHITE, 1));
            miniWallsGame.z().add(item);
            break;
         }
      }
   }

   @EventHandler
   public void a(EntityDeathEvent event) {
      for (MiniWallsGame miniWallsGame : this.manager2.getSessions().d().values()) {
         if (miniWallsGame.z().remove(event.getEntity())) {
            event.getDrops().clear();
            event.setDroppedExp(0);
         }
      }
   }

   @EventHandler
   public void a(InventoryClickEvent event) {
      if (event.getWhoClicked().getInventory() != event.getClickedInventory()) {
         MiniWallsGamer miniWallsGamer = this.a(event.getWhoClicked(), MiniWallsGamer.class);
         if (miniWallsGamer != null && !miniWallsGamer.f()) {
            if (event.getSlot() == 8 || event.getSlotType() == SlotType.ARMOR) {
               event.setCancelled(true);
            }
         }
      }
   }

   private boolean onItemPickup(Player player, Item item) {
      MiniWallsGamer miniWallsGamer = this.a(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.f()) {
         ItemStack item2 = item.getItemStack();
         if (Materials.a(item2.getType())) {
            ItemStack teamWool = miniWallsGamer.getTeamContext().getTeamSettings().getColor().createWoolItemStack(item2.getAmount());
            this.manager2.getEngine().getPlatform().sendCollectItemAnimation(player, item);
            VersionAdapters.get().playSound(item.getWorld(), item.getLocation(), ArcadeSound.ITEM_PICKUP, 1.0F, Randoms.a().nextFloat(1.5F, 2.0F));
            if (player.getInventory().addItem(new ItemStack[]{teamWool}).isEmpty()) {
               miniWallsGamer.getGame().z().remove(item);
               item.remove();
            }
         }
         return true;
      }
      return false;
   }

   @EventHandler
   public void a(PlayerDropItemEvent event) {
      MiniWallsGamer miniWallsGamer = this.a(event.getPlayer(), MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.f()) {
         ItemStack item = event.getItemDrop().getItemStack();
         if (!VersionAdapters.get().isColoredItemStack(item, ColoredBlockType.WOOL, miniWallsGamer.getTeamContext().getTeamSettings().getColor().toArcadeColor())) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(EntityDamageEvent event) {
      if (event.getEntityType() == EntityType.WITHER && event.getCause() != DamageCause.ENTITY_ATTACK) {
         for (MiniWallsGame miniWallsGame : this.manager2.getSessions().d().values()) {
            for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
               if (event.getEntity() == miniWallsTeamContext.getWither()) {
                  event.setCancelled(true);
                  return;
               }
            }
         }
      } else {
         MiniWallsGamer miniWallsGamer = this.a(event.getEntity(), MiniWallsGamer.class);
         if (miniWallsGamer == null || miniWallsGamer.f()) {
            return;
         }

         MiniWallsGame miniWallsGame2 = miniWallsGamer.getGame();
         Player player = miniWallsGamer.toPlayer();
         if (event.getCause() == DamageCause.FALL) {
            if (player.getHealth() <= event.getFinalDamage()) {
               for (MiniWallsGamer miniWallsGamer2 : miniWallsGame2.getGamers()) {
                  if (miniWallsGamer == miniWallsGamer2) {
                     miniWallsGamer2.sendMessage(this.manager2.getMessages().getPlayerFellYou());
                  } else {
                     miniWallsGamer2.sendMessage(this.manager2.getMessages().getPlayerFell(), miniWallsGamer);
                  }
               }

               miniWallsGamer.C();
               event.setCancelled(true);
            }
         } else if (player.getHealth() <= event.getFinalDamage()) {
            for (MiniWallsGamer miniWallsGamer3 : miniWallsGame2.getGamers()) {
               if (miniWallsGamer == miniWallsGamer3) {
                  miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerDiedYou());
               } else {
                  miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerDied(), miniWallsGamer);
               }
            }

            miniWallsGamer.C();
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
         MiniWallsGamer miniWallsGamer = this.a(var3, MiniWallsGamer.class);
         if (miniWallsGamer == null || miniWallsGamer.f()) {
            return;
         }

         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.z().remove(var2)) {
            if (event.getEntity().getType() == EntityType.WITHER) {
               miniWallsGamer.playSound(ArcadeSound.VILLAGER_NO, 1.0F, 1.0F);
               miniWallsGamer.sendMessage(this.manager2.getMessages().getWitherDamageByArrow());
               event.setCancelled(true);
            }

            var2.remove();
         }
      }
   }

   @EventHandler
   public void a(ProjectileHitEvent event) {
      Projectile projectile = event.getEntity();
      if (projectile.getShooter() instanceof Player var3) {
         MiniWallsGamer miniWallsGamer = this.a(var3, MiniWallsGamer.class);
         if (miniWallsGamer == null || miniWallsGamer.f()) {
            return;
         }

         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.z().remove(projectile)) {
            Entity hitEntity = VersionAdapters.get().getProjectileHitEntity(event);
            Block hitBlock = VersionAdapters.get().getProjectileHitBlock(event);
            if (hitEntity != null && hitEntity.getType() == EntityType.WITHER) {
               miniWallsGamer.playSound(ArcadeSound.VILLAGER_NO, 1.0F, 1.0F);
               miniWallsGamer.sendMessage(this.manager2.getMessages().getWitherDamageByArrow());
            } else if (hitBlock != null && Materials.a(hitBlock.getType())) {
               Location location = hitBlock.getLocation();
               BlockFloodFill.a(2, location.getBlock(), block -> {
                  if (Materials.a(block.getType())) {
                     if (miniWallsGame.getMiniWallsStage() != MiniWallsStage.WALLS_FALL || !miniWallsGame.a(block, 2, true)) {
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
   public void b(BlockBreakEvent event) {
      Player player = event.getPlayer();
      MiniWallsGamer miniWallsGamer = this.a(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.f()) {
         Block block = event.getBlock();
         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.getMap().getPlayZone().a(block)) {
            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.WALLS_FALL && miniWallsGame.a(block, 2, true)) {
               player.sendMessage(this.manager2.getMessages().getBlockBreakWall());
               event.setCancelled(true);
               return;
            }

            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH) {
               miniWallsGame.s().remove(block);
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

            BlockPhysics.a(block, block2 -> {
               miniWallsGame.getRollbackQueue().add(block2.getState());
               if (block2 != block) {
                  block.setType(Material.AIR);
               }

               miniWallsGame.getBlockDistanceIndex().b(block2);
            });
         } else {
            event.setCancelled(true);
            player.sendMessage(this.manager2.getMessages().getBlockBreakGeneric());
         }
      }
   }

   @EventHandler
   public void a(BlockPlaceEvent event) {
      Player player = event.getPlayer();
      MiniWallsGamer miniWallsGamer = this.a(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.f()) {
         Block block = event.getBlock();
         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (miniWallsGame.getMap().getPlayZone().a(block)) {
            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.WALLS_FALL && miniWallsGame.a(block, 2, true)) {
               player.sendMessage(miniWallsGame.getMessages().getBlockPlaceWall());
               event.setCancelled(true);
               return;
            }

            if (miniWallsGame.getMiniWallsStage() != MiniWallsStage.DEATH_MATCH) {
               for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
                  if (miniWallsTeamContext.isWitherAlive() && miniWallsTeamContext.getWither().getLocation().distanceSquared(block.getLocation()) <= miniWallsGame.getSettings().getMiniWitherProtection()) {
                     event.setCancelled(true);
                     player.sendMessage(this.manager2.getMessages().getBlockPlaceMiniWither());
                     return;
                  }
               }
            }

            if (miniWallsGame.getMiniWallsStage() == MiniWallsStage.DEATH_MATCH && miniWallsGame.getBlockDistanceIndex().c(event.getBlockPlaced())) {
               miniWallsGame.s().put(event.getBlockPlaced(), 3);
            } else {
               miniWallsGame.getBlockDistanceIndex().a(event.getBlockPlaced());
            }

            miniWallsGame.getRollbackQueue().add(event.getBlockReplacedState());
         } else {
            event.setCancelled(true);
            player.sendMessage(this.manager2.getMessages().getBlockPlaceGeneric());
         }
      }
   }

   @EventHandler
   public void a(BlockFromToEvent event) {
      if (event.getBlock().isLiquid()) {
         for (MiniWallsGame miniWallsGame : this.manager2.getSessions().d().values()) {
            if (miniWallsGame.getMap().getPlayZone().a(event.getBlock())) {
               Block block = event.getToBlock();
               if (miniWallsGame.getMap().getPlayZone().a(block) && !miniWallsGame.getBlockDistanceIndex().c(block)) {
                  miniWallsGame.getBlockDistanceIndex().a(block);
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
   public void a(ExplosionPrimeEvent event) {
      if (event.getEntityType() == EntityType.WITHER_SKULL) {
         WitherSkull witherSkull = (WitherSkull)event.getEntity();
         if (witherSkull.getShooter() instanceof Wither var3) {
            event.setCancelled(true);

            for (MiniWallsGame miniWallsGame : this.manager2.getSessions().d().values()) {
               for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
                  if (miniWallsTeamContext.getWither() == var3) {
                     Location location = witherSkull.getLocation();
                     VersionAdapters.get().playSound(location.getWorld(), location, ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);

                     for (MiniWallsGamer miniWallsGamer : miniWallsGame.getGamers()) {
                        Player player = miniWallsGamer.toPlayer();
                        VersionAdapters.get().spawnParticle(player, ArcadeParticle.EXPLOSION_LARGE, location, 1, 0.2, 0.2, 0.2, 0.0);
                        if (!miniWallsGamer.f() && miniWallsGamer.getTeamContext() != miniWallsTeamContext) {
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
                                 MiniWallsGamer miniWallsGamer2 = miniWallsGamer.z();
                                 if (miniWallsGamer2 == null) {
                                    for (MiniWallsGamer miniWallsGamer3 : miniWallsGame.getGamers()) {
                                       if (miniWallsGamer == miniWallsGamer3) {
                                          miniWallsGamer3.sendMessage(this.manager2.getMessages().getWitherKilledYou(), miniWallsTeamContext);
                                       } else {
                                          Context context = Contexts.a(
                                             miniWallsGamer, text -> text.equals("player_color") ? miniWallsGamer.getTeamContext().getTeamSettings().getColor().getChatColor().toString() : miniWallsTeamContext.getVariable(text)
                                          );
                                          miniWallsGamer3.sendMessage(this.manager2.getMessages().getWitherKilledPlayer(), context);
                                       }
                                    }
                                 } else {
                                    for (MiniWallsGamer miniWallsGamer4 : miniWallsGame.getGamers()) {
                                       Context context2 = Contexts.a(miniWallsTeamContext, text2 -> {
                                          return switch (text2) {
                                             case "player" -> miniWallsGamer.getName();
                                             case "player_color" -> miniWallsGamer.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                                             case "damager" -> miniWallsGamer2.getName();
                                             case "damager_color" -> miniWallsGamer2.getTeamContext().getTeamSettings().getColor().getChatColor().toString();
                                             default -> null;
                                          };
                                       });
                                       if (miniWallsGamer == miniWallsGamer4) {
                                          miniWallsGamer4.sendMessage(this.manager2.getMessages().getWitherKilledYouWithHelp(), context2);
                                       } else {
                                          miniWallsGamer4.sendMessage(this.manager2.getMessages().getWitherKilledPlayerWithHelp(), context2);
                                       }
                                    }
                                 }

                                 miniWallsGamer.C();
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
   public void a(EntityShootBowEvent event) {
      MiniWallsGamer miniWallsGamer = this.a(event.getEntity(), MiniWallsGamer.class);
      if (miniWallsGamer != null && !miniWallsGamer.f()) {
         miniWallsGamer.j(miniWallsGamer.getKit2().c() * 20);
         event.setProjectile(this.manager2.getMiniWallsEntityFactory().spawnArrow(miniWallsGamer.toPlayer(), miniWallsGamer.getTeamContext().getTeamSettings().getColor().getColor(), event.getProjectile().getVelocity(), entity -> {
            MiniWallsGamer miniWallsGamer2 = (MiniWallsGamer)miniWallsGamer.getGame().getGamers().a(entity);
            return miniWallsGamer2 != null && !miniWallsGamer2.f() && miniWallsGamer2.getTeamContext() != miniWallsGamer.getTeamContext();
         }));
         miniWallsGamer.getGame().z().add(event.getProjectile());
         miniWallsGamer.g(miniWallsGamer.u() + 1);
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Location location = event.getFrom();
      Location location2 = event.getTo();
      Player player = event.getPlayer();
      MiniWallsGamer miniWallsGamer = this.a(player, MiniWallsGamer.class);
      if (miniWallsGamer != null && location2 != null && !Locations.a(location, location2)) {
         MiniWallsGame miniWallsGame = miniWallsGamer.getGame();
         if (!miniWallsGame.getMap().getPlayZone().a(location2)) {
            if (miniWallsGamer.f()) {
               player.setFlying(true);
               event.setTo(miniWallsGame.getMap().getSpectator());
            } else if (miniWallsGame.getPhase() == miniWallsGame.getPhaseLifecycle().getPlaying()) {
               if (location2.getBlockY() < miniWallsGame.getMap().getPlayZone().b().getBlockY()) {
                  event.setTo(miniWallsGamer.getTeamContext().getTeamSettings().getSpawn());
                  MiniWallsGamer miniWallsGamer2 = miniWallsGamer.z();
                  Context context = Contexts.a(miniWallsGamer, text -> {
                     if (text.equals("damager")) {
                        return miniWallsGamer2.getName();
                     } else {
                        return text.equals("damager_color") ? miniWallsGamer2.getTeamContext().getTeamSettings().getColor().getChatColor().toString() : null;
                     }
                  });

                  for (MiniWallsGamer miniWallsGamer3 : miniWallsGame.getGamers()) {
                     if (miniWallsGamer2 == null) {
                        if (miniWallsGamer == miniWallsGamer3) {
                           miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerFellYou());
                        } else {
                           miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerFell(), miniWallsGamer);
                        }
                     } else if (miniWallsGamer == miniWallsGamer3) {
                        miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerVoidYou(), context);
                     } else if (miniWallsGamer3 == miniWallsGamer2) {
                        miniWallsGamer3.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
                        miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerVoidByYou().a(context).concat(" §a+" + miniWallsGamer3.getKit2().d() + "§c❤"));
                     } else {
                        miniWallsGamer3.sendMessage(this.manager2.getMessages().getPlayerVoidByPlayer(), context);
                     }
                  }

                  miniWallsGamer.C();
               } else {
                  event.setTo(event.getFrom());
               }
            }
         }
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent event) {
      if (event.getEntityType() == EntityType.WITHER) {
         Wither wither = (Wither)event.getEntity();

         for (MiniWallsGame miniWallsGame : this.manager2.getSessions().d().values()) {
            for (MiniWallsTeamContext miniWallsTeamContext : miniWallsGame.getTeamContexts()) {
               if (wither == miniWallsTeamContext.getWither()) {
                  MiniWallsGamer miniWallsGamer = this.a(event.getDamager(), MiniWallsGamer.class);
                  if (miniWallsGamer != null && !miniWallsGamer.f() && miniWallsGamer.getTeamContext() != miniWallsTeamContext) {
                     ItemStack mainHand = VersionAdapters.get().getMainHandItem(this.manager2.getEngine().getPlatform(), miniWallsGamer.toPlayer());
                     if (mainHand == null || mainHand.getType() == Material.AIR) {
                        event.setDamage(Math.min(event.getDamage(), 1.0));
                     }

                     miniWallsGamer.h((int)(miniWallsGamer.v() + event.getDamage()));
                     if (wither.getHealth() > 30.0 && wither.getHealth() - event.getDamage() <= 30.0) {
                        miniWallsTeamContext.getMembers().forEach(miniWallsGamer2 -> miniWallsGamer2.sendActionBar(this.manager2.getMessages().getWitherLowHp()));
                     }

                     if (wither.getHealth() <= event.getDamage()) {
                        wither.remove();
                        miniWallsGame.getViewers().b(miniWallsTeamContext.getHologram());
                        miniWallsTeamContext.setHologram((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);
                        event.setCancelled(true);
                        miniWallsGame.A().entrySet().removeIf(entry -> {
                           MiniWallsTeam miniWallsTeam = (MiniWallsTeam)entry.getValue();
                           boolean flag = miniWallsTeam.getTeamContext() == miniWallsTeamContext;
                           if (flag) {
                              miniWallsTeam.b(1);
                              this.manager2.getSessions().e().remove(entry.getKey());
                              miniWallsGame.getManager().a((UUID)entry.getKey(), miniWallsTeam);
                           }

                           return flag;
                        });
                        miniWallsGamer.i(miniWallsGamer.w() + 1);

                        for (MiniWallsGamer miniWallsGamer3 : miniWallsGame.getGamers()) {
                           miniWallsGamer3.playSound(ArcadeSound.WITHER_DEATH, 1.0F, 1.0F);
                           if (miniWallsGamer3.getTeamContext() == miniWallsTeamContext) {
                              miniWallsGamer3.sendTitle(this.manager2.getMessages().getWitherDiedTitle(), this.manager2.getMessages().getWitherDiedSubtitle(), 20, 45, 20);
                           } else {
                              miniWallsGamer3.sendTitle(this.manager2.getMessages().getWitherDied(), TextRenderer.text, miniWallsTeamContext, 20, 45, 20);
                           }

                           if (miniWallsGamer3 == miniWallsGamer) {
                              miniWallsGamer3.sendMessage(this.manager2.getMessages().getWitherKilledByYou(), miniWallsTeamContext);
                           } else {
                              Context context = Contexts.a(miniWallsTeamContext, text -> {
                                 if (text.equals("damager")) {
                                    return miniWallsGamer.getName();
                                 } else {
                                    return text.equals("damager_color") ? miniWallsGamer.getTeamContext().getTeamSettings().getColor().getChatColor().toString() : null;
                                 }
                              });
                              miniWallsGamer3.sendMessage(this.manager2.getMessages().getWitherKilledByPlayer(), context);
                           }
                        }

                        miniWallsGame.E();
                     }
                  } else {
                     event.setCancelled(true);
                  }

                  return;
               }
            }
         }
      } else {
         MiniWallsGamer miniWallsGamer4 = this.a(event.getEntity(), MiniWallsGamer.class);
         if (miniWallsGamer4 == null || miniWallsGamer4.f()) {
            return;
         }

         MiniWallsGame miniWallsGame2 = miniWallsGamer4.getGame();
         Player player = miniWallsGamer4.toPlayer();
         double doubleVal = player.getHealth() - event.getFinalDamage();
         if (event.getDamager() instanceof Projectile var7 && var7.getShooter() instanceof Player var8) {
            MiniWallsGamer miniWallsGamer5 = this.a(var8, MiniWallsGamer.class);
            if (miniWallsGamer5 == null || miniWallsGamer5.f() || miniWallsGamer4.getTeamContext() == miniWallsGamer5.getTeamContext()) {
               event.setCancelled(true);
               return;
            }

            miniWallsGamer4.a(miniWallsGamer5);
            miniWallsGamer5.g(miniWallsGamer5.u() + 1);
            if (!(doubleVal <= 0.0)) {
               Context context2 = Contexts.a(miniWallsGamer4, text2 -> text2.equals("health") ? Strings.a(doubleVal, 2) : null);
               miniWallsGamer5.sendMessage(this.manager2.getMessages().getPlayerShotByYouHp(), context2);
               return;
            }

            Context context3 = Contexts.a(miniWallsGamer4, text3 -> {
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
                  miniWallsGamer6.sendMessage(this.manager2.getMessages().getPlayerShotYou(), context3);
               } else if (miniWallsGamer6 == miniWallsGamer5) {
                  miniWallsGamer6.sendMessage(this.manager2.getMessages().getPlayerShotByYou().a(context3).concat(" §a+" + miniWallsGamer6.getKit2().d() + "§c❤"));
               } else {
                  miniWallsGamer6.sendMessage(this.manager2.getMessages().getPlayerShotByPlayer().a(context3));
               }
            }

            miniWallsGamer4.C();
         } else if (event.getDamager().getType() == EntityType.PLAYER && !miniWallsGamer4.f()) {
            MiniWallsGamer miniWallsGamer7 = this.a(event.getDamager(), MiniWallsGamer.class);
            if (miniWallsGamer7 == null || miniWallsGamer7.f()) {
               return;
            }

            if (miniWallsGamer4.getTeamContext() != miniWallsGamer7.getTeamContext()) {
               miniWallsGamer4.a(miniWallsGamer7);
               if (!(doubleVal <= 0.0)) {
                  return;
               }

               miniWallsGamer7.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
               Context context4 = Contexts.a(miniWallsGamer4, text4 -> {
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
                     miniWallsGamer8.sendMessage(this.manager2.getMessages().getPlayerKilledYou(), context4);
                  } else if (miniWallsGamer8 == miniWallsGamer7) {
                     miniWallsGamer8.sendMessage(this.manager2.getMessages().getPlayerKilledByYou().a(context4).concat(" §a+" + miniWallsGamer8.getKit2().d() + "§c❤"));
                  } else {
                     miniWallsGamer8.sendMessage(this.manager2.getMessages().getPlayerKilledByPlayer(), context4);
                  }
               }

               miniWallsGamer4.C();
            }
         }

         event.setCancelled(true);
      }
   }
}
