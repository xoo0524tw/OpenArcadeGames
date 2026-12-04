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
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;
import ro.fr33styler.arcade.support.random.Randoms;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.UUID;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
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
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.MaterialData;
import org.bukkit.util.BlockIterator;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsListener extends GameListener {
   private final MiniWallsManager a;

   public MiniWallsListener(MiniWallsManager var1) {
      super(var1);
      this.a = var1;
   }

   @EventHandler
   public void a(ItemSpawnEvent var1) {
      Item var2 = var1.getEntity();

      for (MiniWallsGame var4 : this.a.getSessions().d().values()) {
         if (var4.getMap().e().a(var1.getLocation())) {
            Material var5 = var2.getItemStack().getType();
            if (!var4.AAsBlockPartySettings().y() && (!var5.isBlock() || var4.AAsBlockPartySettings().z().contains(var5))) {
               var1.setCancelled(true);
               break;
            }

            var2.setItemStack(new ItemStack(Material.WOOL));
            var4.z().add(var2);
            break;
         }
      }
   }

   @EventHandler
   public void a(EntityDeathEvent var1) {
      for (MiniWallsGame var3 : this.a.getSessions().d().values()) {
         if (var3.z().remove(var1.getEntity())) {
            var1.getDrops().clear();
            var1.setDroppedExp(0);
         }
      }
   }

   @EventHandler
   public void a(InventoryClickEvent var1) {
      if (var1.getWhoClicked().getInventory() != var1.getClickedInventory()) {
         MiniWallsGamer var2 = this.a(var1.getWhoClicked(), MiniWallsGamer.class);
         if (var2 != null && !var2.f()) {
            if (var1.getSlot() == 8 || var1.getSlotType() == SlotType.ARMOR) {
               var1.setCancelled(true);
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerPickupItemEvent var1) {
      MiniWallsGamer var2 = this.a(var1.getPlayer(), MiniWallsGamer.class);
      if (var2 != null && !var2.f()) {
         var1.setCancelled(true);
         Item var3 = var1.getItem();
         Player var4 = var2.toPlayer();
         ItemStack var5 = var3.getItemStack();
         if (Materials.a(var5.getType())) {
            var5.setData(new MaterialData(var5.getType(), (byte)var2.x().h().a().a()));
            this.a.d().k().a(var4, var3);
            var3.getWorld().playSound(var3.getLocation(), LegacySounds.z, 1.0F, Randoms.a().nextFloat(1.5F, 2.0F));
            if (var4.getInventory().addItem(new ItemStack[]{var5}).isEmpty()) {
               var2.getGame().z().remove(var3);
               var3.remove();
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerDropItemEvent var1) {
      MiniWallsGamer var2 = this.a(var1.getPlayer(), MiniWallsGamer.class);
      if (var2 != null && !var2.f()) {
         ItemStack var3 = var1.getItemDrop().getItemStack();
         if (var3.getType() != Material.WOOL || var3.getData().getData() != var2.x().h().a().a()) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(EntityDamageEvent var1) {
      if (var1.getEntityType() == EntityType.WITHER && var1.getCause() != DamageCause.ENTITY_ATTACK) {
         for (MiniWallsGame var9 : this.a.getSessions().d().values()) {
            for (MiniWallsTeamContext var7 : var9.D()) {
               if (var1.getEntity() == var7.i()) {
                  var1.setCancelled(true);
                  return;
               }
            }
         }
      } else {
         MiniWallsGamer var2 = this.a(var1.getEntity(), MiniWallsGamer.class);
         if (var2 == null || var2.f()) {
            return;
         }

         MiniWallsGame var3 = var2.getGame();
         Player var4 = var2.toPlayer();
         if (var1.getCause() == DamageCause.FALL) {
            if (var4.getHealth() <= var1.getFinalDamage()) {
               for (MiniWallsGamer var6 : var3.getGamers()) {
                  if (var2 == var6) {
                     var6.sendMessage(this.a.F().bd());
                  } else {
                     var6.a(this.a.F().be(), var2);
                  }
               }

               var2.C();
               var1.setCancelled(true);
            }
         } else if (var4.getHealth() <= var1.getFinalDamage()) {
            for (MiniWallsGamer var13 : var3.getGamers()) {
               if (var2 == var13) {
                  var13.sendMessage(this.a.F().bg());
               } else {
                  var13.a(this.a.F().bf(), var2);
               }
            }

            var2.C();
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent var1) {
      if (var1.getDamager() instanceof Projectile var2 && var2.getShooter() instanceof Player var3) {
         MiniWallsGamer var7 = this.a(var3, MiniWallsGamer.class);
         if (var7 == null || var7.f()) {
            return;
         }

         MiniWallsGame var5 = var7.getGame();
         if (var5.z().remove(var2)) {
            if (var1.getEntity().getType() == EntityType.WITHER) {
               var7.a(LegacySounds.cK, 1.0F, 1.0F);
               var7.sendMessage(this.a.F().bu());
               var1.setCancelled(true);
            }

            var2.remove();
         }
      }
   }

   @EventHandler
   public void a(ProjectileHitEvent var1) {
      Projectile var2 = var1.getEntity();
      if (var2.getShooter() instanceof Player var3) {
         MiniWallsGamer var9 = this.a(var3, MiniWallsGamer.class);
         if (var9 == null || var9.f()) {
            return;
         }

         MiniWallsGame var5 = var9.getGame();
         if (var5.z().remove(var2)) {
            BlockIterator var6 = new BlockIterator(var2.getWorld(), var2.getLocation().toVector(), var2.getVelocity().normalize(), 0.0, 4);
            Block var7 = null;

            while (var6.hasNext()) {
               var7 = var6.next();
               if (var7.getType() != Material.AIR) {
                  break;
               }
            }

            if (var7 != null && Materials.a(var7.getType())) {
               Location var8 = var7.getLocation();
               BlockFloodFill.a(2, var8.getBlock(), var2x -> {
                  if (Materials.a(var2x.getType())) {
                     if (var5.u() != MiniWallsStage.WALLS_FALL || !var5.a(var2x, 2, true)) {
                        if (var5.u() != MiniWallsStage.DEATH_MATCH) {
                           Location var3x = var2x.getLocation();

                           for (MiniWallsTeamContext var7x : var5.D()) {
                              Location var8x = var7x.h().b();
                              if (var7x.l() && var7x.i().getLocation().distanceSquared(var3x) <= 24.0) {
                                 return;
                              }

                              if (var7x.m() && var2x.getY() == var8x.getBlockY() - 1 && var8x.distanceSquared(var3x) <= 64.0) {
                                 return;
                              }
                           }
                        }

                        var5.b().add(var2x.getState());
                        var8.getWorld().playEffect(var2x.getLocation(), Effect.STEP_SOUND, var2x.getType());
                        var2x.setType(Material.AIR);
                     }
                  }
               });
            }

            var2.remove();
         }
      }
   }

   @EventHandler
   public void b(BlockBreakEvent var1) {
      Player var2 = var1.getPlayer();
      MiniWallsGamer var3 = this.a(var2, MiniWallsGamer.class);
      if (var3 != null && !var3.f()) {
         Block var4 = var1.getBlock();
         MiniWallsGame var5 = var3.getGame();
         if (var5.getMap().e().a(var4)) {
            if (var5.u() == MiniWallsStage.WALLS_FALL && var5.a(var4, 2, true)) {
               var2.sendMessage(this.a.F().aN());
               var1.setCancelled(true);
               return;
            }

            if (var5.u() == MiniWallsStage.DEATH_MATCH) {
               var5.s().remove(var4);
            } else {
               for (MiniWallsTeamContext var9 : var5.D()) {
                  Location var10 = var9.h().b();
                  Location var11 = var4.getLocation();
                  if (var9.l() && var9.i().getLocation().distanceSquared(var11) <= var5.AAsBlockPartySettings().t()) {
                     var1.setCancelled(true);
                     var2.sendMessage(var5.e().aP());
                     return;
                  }

                  if (var9.m() && var4.getY() == var10.getBlockY() - 1 && var10.distanceSquared(var11) <= 64.0) {
                     var1.setCancelled(true);
                     var2.sendMessage(var5.e().aO());
                     return;
                  }
               }
            }

            BlockPhysics.a(var4, var2x -> {
               var5.b().add(var2x.getState());
               if (var2x != var4) {
                  var4.setType(Material.AIR);
               }

               var5.r().b(var2x);
            });
         } else {
            var1.setCancelled(true);
            var2.sendMessage(this.a.F().aO());
         }
      }
   }

   @EventHandler
   public void a(BlockPlaceEvent var1) {
      Player var2 = var1.getPlayer();
      MiniWallsGamer var3 = this.a(var2, MiniWallsGamer.class);
      if (var3 != null && !var3.f()) {
         Block var4 = var1.getBlock();
         MiniWallsGame var5 = var3.getGame();
         if (var5.getMap().e().a(var4)) {
            if (var5.u() == MiniWallsStage.WALLS_FALL && var5.a(var4, 2, true)) {
               var2.sendMessage(var5.e().aQ());
               var1.setCancelled(true);
               return;
            }

            if (var5.u() != MiniWallsStage.DEATH_MATCH) {
               for (MiniWallsTeamContext var9 : var5.D()) {
                  if (var9.l() && var9.i().getLocation().distanceSquared(var4.getLocation()) <= var5.AAsBlockPartySettings().t()) {
                     var1.setCancelled(true);
                     var2.sendMessage(this.a.F().aS());
                     return;
                  }
               }
            }

            if (var5.u() == MiniWallsStage.DEATH_MATCH && var5.r().c(var1.getBlockPlaced())) {
               var5.s().put(var1.getBlockPlaced(), 3);
            } else {
               var5.r().a(var1.getBlockPlaced());
            }

            var5.b().add(var1.getBlockReplacedState());
         } else {
            var1.setCancelled(true);
            var2.sendMessage(this.a.F().aR());
         }
      }
   }

   @EventHandler
   public void a(BlockFromToEvent var1) {
      if (var1.getBlock().isLiquid()) {
         for (MiniWallsGame var3 : this.a.getSessions().d().values()) {
            if (var3.getMap().e().a(var1.getBlock())) {
               Block var4 = var1.getToBlock();
               if (var3.getMap().e().a(var4) && !var3.r().c(var4)) {
                  var3.r().a(var4);
                  var3.b().add(var4.getState());
               } else {
                  var1.setCancelled(true);
               }
               break;
            }
         }
      }
   }

   @EventHandler
   public void a(ExplosionPrimeEvent var1) {
      if (var1.getEntityType() == EntityType.WITHER_SKULL) {
         WitherSkull var2 = (WitherSkull)var1.getEntity();
         if (var2.getShooter() instanceof Wither var3) {
            var1.setCancelled(true);

            for (MiniWallsGame var5 : this.a.getSessions().d().values()) {
               for (MiniWallsTeamContext var9 : var5.D()) {
                  if (var9.i() == var3) {
                     Location var10 = var2.getLocation();

                     for (MiniWallsGamer var12 : var5.getGamers()) {
                        Player var13 = var12.toPlayer();
                        var13.playSound(var10, LegacySounds.p, 1.0F, 1.0F);
                        var13.playEffect(var10, Effect.EXPLOSION_LARGE, 5);
                        if (!var12.f() && var12.x() != var9) {
                           double var14 = var13.getLocation().distanceSquared(var10);
                           if (var14 <= 10.0) {
                              Vector var16 = var13.getLocation().subtract(var10).toVector().normalize();
                              var16.setY(var16.getY() * var5.AAsBlockPartySettings().v());
                              var16.setX(var16.getX() * var5.AAsBlockPartySettings().w());
                              var16.setZ(var16.getZ() * var5.AAsBlockPartySettings().w());
                              var13.setVelocity(var16);
                              if (var13.getHealth() > 3.5) {
                                 var13.damage(3.5);
                              } else {
                                 MiniWallsGamer var17 = var12.z();
                                 if (var17 == null) {
                                    for (MiniWallsGamer var19 : var5.getGamers()) {
                                       if (var12 == var19) {
                                          var19.a(this.a.F().bq(), var9);
                                       } else {
                                          Context var20 = Contexts.a(
                                             var12, var2x -> var2x.equals("player_color") ? var12.x().h().a().c().toString() : var9.getVariable(var2x)
                                          );
                                          var19.a(this.a.F().bs(), var20);
                                       }
                                    }
                                 } else {
                                    for (MiniWallsGamer var23 : var5.getGamers()) {
                                       Context var24 = Contexts.a(var9, var2x -> {
                                          return switch (var2x) {
                                             case "player" -> var12.p();
                                             case "player_color" -> var12.x().h().a().c().toString();
                                             case "damager" -> var17.p();
                                             case "damager_color" -> var17.x().h().a().c().toString();
                                             default -> null;
                                          };
                                       });
                                       if (var12 == var23) {
                                          var23.a(this.a.F().br(), var24);
                                       } else {
                                          var23.a(this.a.F().bt(), var24);
                                       }
                                    }
                                 }

                                 var12.C();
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
   public void a(EntityShootBowEvent var1) {
      MiniWallsGamer var2 = this.a(var1.getEntity(), MiniWallsGamer.class);
      if (var2 != null && !var2.f()) {
         var2.j(var2.l().c() * 20);
         var1.setProjectile(this.a.B().a(var2.toPlayer(), var2.x().h().a().b(), var1.getProjectile().getVelocity(), var1x -> {
            MiniWallsGamer var2x = (MiniWallsGamer)var2.getGame().getGamers().a(var1x);
            return var2x != null && !var2x.f() && var2x.x() != var2.x();
         }));
         var2.getGame().z().add(var1.getProjectile());
         var2.g(var2.u() + 1);
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getFrom();
      Location var3 = var1.getTo();
      Player var4 = var1.getPlayer();
      MiniWallsGamer var5 = this.a(var4, MiniWallsGamer.class);
      if (var5 != null && var3 != null && !Locations.a(var2, var3)) {
         MiniWallsGame var6 = var5.getGame();
         if (!var6.getMap().e().a(var3)) {
            if (var5.f()) {
               var4.setFlying(true);
               var1.setTo(var6.getMap().f());
            } else if (var6.getPhase() == var6.getPhaseLifecycle().getPlaying()) {
               if (var3.getBlockY() < var6.getMap().e().b().getBlockY()) {
                  var1.setTo(var5.x().h().b());
                  MiniWallsGamer var7 = var5.z();
                  Context var8 = Contexts.a(var5, var1x -> {
                     if (var1x.equals("damager")) {
                        return var7.p();
                     } else {
                        return var1x.equals("damager_color") ? var7.x().h().a().c().toString() : null;
                     }
                  });

                  for (MiniWallsGamer var10 : var6.getGamers()) {
                     if (var7 == null) {
                        if (var5 == var10) {
                           var10.sendMessage(this.a.F().bd());
                        } else {
                           var10.a(this.a.F().be(), var5);
                        }
                     } else if (var5 == var10) {
                        var10.a(this.a.F().bc(), var8);
                     } else if (var10 == var7) {
                        var10.a(LegacySounds.cj, 1.0F, 1.0F);
                        var10.sendMessage(this.a.F().ba().a(var8).concat(" §a+" + var10.l().d() + "§c❤"));
                     } else {
                        var10.a(this.a.F().bb(), var8);
                     }
                  }

                  var5.C();
               } else {
                  var1.setTo(var1.getFrom());
               }
            }
         }
      }
   }

   @EventHandler
   public void b(EntityDamageByEntityEvent var1) {
      if (var1.getEntityType() == EntityType.WITHER) {
         Wither var13 = (Wither)var1.getEntity();

         for (MiniWallsGame var15 : this.a.getSessions().d().values()) {
            for (MiniWallsTeamContext var18 : var15.D()) {
               if (var13 == var18.i()) {
                  MiniWallsGamer var22 = this.a(var1.getDamager(), MiniWallsGamer.class);
                  if (var22 != null && !var22.f() && var22.x() != var18) {
                     if (var22.toPlayer().getInventory().getItemInHand() == null) {
                        var1.setDamage(Math.min(var1.getDamage(), 1.0));
                     }

                     var22.h((int)(var22.v() + var1.getDamage()));
                     if (var13.getHealth() > 30.0 && var13.getHealth() - var1.getDamage() <= 30.0) {
                        var18.k().forEach(var1x -> var1x.a(this.a.d().k(), this.a.F().bl()));
                     }

                     if (var13.getHealth() <= var1.getDamage()) {
                        var13.remove();
                        var15.o().b(var18.j());
                        var18.a((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);
                        var1.setCancelled(true);
                        var15.A().entrySet().removeIf(var3x -> {
                           MiniWallsTeam var4x = (MiniWallsTeam)var3x.getValue();
                           boolean var5x = var4x.a() == var18;
                           if (var5x) {
                              var4x.b(1);
                              this.a.getSessions().e().remove(var3x.getKey());
                              var15.getManager().a((UUID)var3x.getKey(), var4x);
                           }

                           return var5x;
                        });
                        var22.i(var22.w() + 1);

                        for (MiniWallsGamer var27 : var15.getGamers()) {
                           var27.a(LegacySounds.bt, 1.0F, 1.0F);
                           if (var27.x() == var18) {
                              var27.a(this.a.d().k(), this.a.F().bm(), this.a.F().bn(), 20, 45, 20);
                           } else {
                              var27.a(this.a.d().k(), this.a.F().bk(), TextRenderer.a, var18, 20, 45, 20);
                           }

                           if (var27 == var22) {
                              var27.a(this.a.F().bo(), var18);
                           } else {
                              Context var29 = Contexts.a(var18, var1x -> {
                                 if (var1x.equals("damager")) {
                                    return var22.p();
                                 } else {
                                    return var1x.equals("damager_color") ? var22.x().h().a().c().toString() : null;
                                 }
                              });
                              var27.a(this.a.F().bp(), var29);
                           }
                        }

                        var15.E();
                     }
                  } else {
                     var1.setCancelled(true);
                  }

                  return;
               }
            }
         }
      } else {
         MiniWallsGamer var2 = this.a(var1.getEntity(), MiniWallsGamer.class);
         if (var2 == null || var2.f()) {
            return;
         }

         MiniWallsGame var3 = var2.getGame();
         Player var4 = var2.toPlayer();
         double var5 = var4.getHealth() - var1.getFinalDamage();
         if (var1.getDamager() instanceof Projectile var7 && var7.getShooter() instanceof Player var8) {
            MiniWallsGamer var21 = this.a(var8, MiniWallsGamer.class);
            if (var21 == null || var21.f() || var2.x() == var21.x()) {
               var1.setCancelled(true);
               return;
            }

            var2.a(var21);
            var21.g(var21.u() + 1);
            if (!(var5 <= 0.0)) {
               Context var24 = Contexts.a(var2, var2x -> var2x.equals("health") ? Strings.a(var5, 2) : null);
               var21.a(this.a.F().aX(), var24);
               return;
            }

            Context var23 = Contexts.a(var2, var2x -> {
               return switch (var2x) {
                  case "damager" -> var21.p();
                  case "damager_color" -> var21.x().h().a().c().toString();
                  case "damaged" -> var2.p();
                  case "damaged_color" -> var2.x().h().a().c().toString();
                  default -> null;
               };
            });

            for (MiniWallsGamer var28 : var3.getGamers()) {
               if (var28 == var2) {
                  var28.a(this.a.F().aZ(), var23);
               } else if (var28 == var21) {
                  var28.sendMessage(this.a.F().aW().a(var23).concat(" §a+" + var28.l().d() + "§c❤"));
               } else {
                  var28.sendMessage(this.a.F().aY().a(var23));
               }
            }

            var2.C();
         } else if (var1.getDamager().getType() == EntityType.PLAYER && !var2.f()) {
            MiniWallsGamer var20 = this.a(var1.getDamager(), MiniWallsGamer.class);
            if (var20 == null || var20.f()) {
               return;
            }

            if (var2.x() != var20.x()) {
               var2.a(var20);
               if (!(var5 <= 0.0)) {
                  return;
               }

               var20.a(LegacySounds.cj, 1.0F, 1.0F);
               Context var10 = Contexts.a(var2, var2x -> {
                  return switch (var2x) {
                     case "damager" -> var20.p();
                     case "damager_color" -> var20.x().h().a().c().toString();
                     case "damaged" -> var2.p();
                     case "damaged_color" -> var2.x().h().a().c().toString();
                     default -> null;
                  };
               });

               for (MiniWallsGamer var12 : var3.getGamers()) {
                  if (var12 == var2) {
                     var12.a(this.a.F().aV(), var10);
                  } else if (var12 == var20) {
                     var12.sendMessage(this.a.F().aT().a(var10).concat(" §a+" + var12.l().d() + "§c❤"));
                  } else {
                     var12.a(this.a.F().aU(), var10);
                  }
               }

               var2.C();
            }
         }

         var1.setCancelled(true);
      }
   }
}
