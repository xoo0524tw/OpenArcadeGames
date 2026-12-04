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
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;

import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FallingBlock;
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
import org.bukkit.util.BlockIterator;
import org.bukkit.util.Vector;

public class PartyGamesListener extends GameListener {
   private final PartyGamesManager a;
   private static final BlockFace[] b = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};

   public PartyGamesListener(PartyGamesManager var1) {
      super(var1);
      this.a = var1;
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getFrom();
      Location var3 = var1.getTo();
      Player var4 = var1.getPlayer();
      PartyGamesGamer var5 = this.a(var4, PartyGamesGamer.class);
      if (var5 != null && var3 != null && !Locations.a(var2, var3)) {
         PartyGamesGame var6 = var5.getGame();
         if (var5.f()) {
            PartyRound var7 = var6.v();
            if (var7 == null) {
               if (Locations.b(var6.getMap().e(), var3) >= 3600.0) {
                  var4.setFlying(true);
                  var1.setTo(var6.getMap().e());
               }
            } else if (!var7.b().c().a(var3)) {
               var4.setFlying(true);
               var1.setTo(var7.b().b());
            }
         } else if (var6.o() && var6.r()) {
            var1.setTo(var2);
         } else if (var6.q() && !var6.v().b().c().a(var3)) {
            var1.setTo(var2);
         }
      }
   }

   @EventHandler
   public void a(EntityDeathEvent var1) {
      for (PartyGamesGame var3 : this.a.getSessions().d().values()) {
         if (var3.q() && var3.v() instanceof AnimalSlaughterRound var4 && var4.k().remove(var1.getEntity().getUniqueId()) != null) {
            var1.getDrops().clear();
            var1.setDroppedExp(0);
            break;
         }
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getDamager(), PartyGamesGamer.class);
      if (var2 != null && !var2.f()) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof AnimalSlaughterRound var4) {
            Player var7 = var2.toPlayer();
            if (var7.getInventory().getHeldItemSlot() == 0) {
               LivingEntity var6 = (LivingEntity)var4.k().get(var1.getEntity().getUniqueId());
               if (var6 != null && var6.getCustomName() != null && var6.getNoDamageTicks() == 0) {
                  var1.setDamage(1.0);
                  if (var6.getCustomName().equals("§c-50%")) {
                     var2.o().a(var2.o().a() / 2);
                     var1.setDamage(3.0);
                  }

                  if (var6.getHealth() <= var1.getDamage()) {
                     if (var6.getCustomName().equals("§a+1")) {
                        var2.o().a(var2.o().a() + 1);
                     } else if (var6.getCustomName().equals("§a+3")) {
                        var2.o().a(var2.o().a() + 3);
                     } else if (var6.getCustomName().equals("§a+5")) {
                        var2.o().a(var2.o().a() + 5);
                     }

                     var2.a(LegacySounds.cj, 1.0F, 1.0F);
                     var6.getWorld().playEffect(var6.getLocation(), Effect.STEP_SOUND, Material.REDSTONE_BLOCK);
                  }
               } else {
                  var1.setCancelled(true);
               }
            } else {
               var1.setDamage(0.0);
            }
         }
      }
   }

   @EventHandler
   public void a(EntityDamageEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getEntity(), PartyGamesGamer.class);
      if (var2 != null && !var2.f()) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof AvalancheRound) {
            var1.setDamage(0.0);
         }
      }
   }

   @EventHandler
   public void b(EntityDamageEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getEntity(), PartyGamesGamer.class);
      if (var2 != null && !var2.f() && var1.getCause() != DamageCause.PROJECTILE) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof FrozenFloorRound) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f()) {
         PartyGamesGame var4 = var3.getGame();
         if (var4.q() && var4.v() instanceof FrozenFloorRound) {
            FrozenFloorGamer var5 = (FrozenFloorGamer)var3.o();
            if (System.currentTimeMillis() - var5.d() >= 150L) {
               var5.b(var5.b() + 1);
               var5.a(System.currentTimeMillis());
            } else {
               var1.setCancelled(true);
            }

            ItemStack var6 = var2.getInventory().getItemInHand();
            var6.setAmount(16);
            var2.getInventory().setItemInHand(var6);
         }
      }
   }

   @EventHandler
   public void b(EntityDamageByEntityEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getEntity(), PartyGamesGamer.class);
      if (var2 != null && !var2.f() && var1.getCause() == DamageCause.PROJECTILE) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof FrozenFloorRound && ((Snowball)var1.getDamager()).getShooter() instanceof Player var4) {
            PartyGamesGamer var6 = this.a(var4, PartyGamesGamer.class);
            if (var6 == null) {
               var1.setCancelled(true);
            } else {
               var1.setDamage(0.02);
               var2.toPlayer().setHealth(20.0);
               var2.toPlayer().setVelocity(var1.getDamager().getVelocity().normalize().setY(0.3));
               ((FrozenFloorGamer)var2.o()).b(var6);
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void b(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      PartyGamesGamer var4 = this.a(var3, PartyGamesGamer.class);
      if (var4 != null && !var4.f() && var2 != null) {
         PartyGamesGame var5 = var4.getGame();
         if (var5.q() && var5.v() instanceof FrozenFloorRound var6 && !Locations.a(var1.getFrom(), var2) && !var6.b().c().a(var2)) {
            var1.setTo(var6.b().b());
            var4.a(true);
            FrozenFloorGamer var10 = (FrozenFloorGamer)var4.o();
            if (var10.c() != null) {
               var10.c().a(LegacySounds.cj, 1.0F, 1.0F);
            }

            for (PartyGamesGamer var9 : var5.getGamers()) {
               if (!var9.f()) {
                  var9.o().a(var9.o().a() + 1);
               }
            }

            if (var5.getGamers().a() <= 1) {
               var6.h();
            }
         }
      }
   }

   @EventHandler
   public void b(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f() && var1.getAction() == Action.RIGHT_CLICK_BLOCK) {
         PartyGamesGame var4 = var3.getGame();
         Block var5 = var1.getClickedBlock();
         if (var4.q() && var4.v() instanceof HoeHoeHoeRound var6 && var5 != null && var2.getInventory().getHeldItemSlot() == 0) {
            HoeHoeHoeGamer var14 = (HoeHoeHoeGamer)var3.o();
            if (var6.b().e().a(var5) && !Materials.a(var5.getType())) {
               if (var3.o().a() > 0) {
                  boolean var8 = true;

                  for (BlockFace var12 : b) {
                     Block var13 = var5.getRelative(var12);
                     if (var13.getType() == Material.WOOL && var13.getData() == var14.b().a()) {
                        var8 = false;
                        break;
                     }
                  }

                  if (var8) {
                     var3.a(var4.e().aS());
                     return;
                  }
               }

               var14.a(var14.a() + 1);
               var4.b().add(var5.getState());
               var5.setType(Material.WOOL);
               var5.setData((byte)var14.b().a());
               Location var15 = var5.getLocation().add(0.5, 0.9, 0.5);
               var2.spigot().playEffect(var15, Effect.CLOUD, 0, 0, 0.1F, 0.1F, 0.1F, 2.0F, 3, 5);
               var2.spigot().playEffect(var15, Effect.SMOKE, 0, 0, 0.1F, 0.1F, 0.1F, 2.0F, 3, 5);
            }
         }
      }
   }

   @EventHandler
   public void a(VehicleDestroyEvent var1) {
      for (PartyGamesGame var3 : this.a.getSessions().d().values()) {
         if (var3.q() && var3.v() instanceof MinecartRacingRound var4 && var4.k().contains(var1.getVehicle())) {
            var1.setCancelled(true);
            break;
         }
      }
   }

   @EventHandler
   public void a(VehicleExitEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getExited(), PartyGamesGamer.class);
      if (var2 != null && !var2.f()) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof MinecartRacingRound) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(ProjectileHitEvent var1) {
      if (var1.getEntityType() == EntityType.ARROW) {
         Projectile var2 = var1.getEntity();
         if (var2.getShooter() instanceof Player var3) {
            BlockIterator var12 = new BlockIterator(var2.getWorld(), var2.getLocation().toVector(), var2.getVelocity().normalize(), 0.0, 4);
            Block var5 = null;

            while (true) {
               if (var12.hasNext()) {
                  var5 = var12.next();
                  if (var5.getType() == Material.AIR) {
                     continue;
                  }
               }

               PartyGamesGamer var6 = this.a(var3, PartyGamesGamer.class);
               if (var6 == null || var6.f() || var5 == null) {
                  return;
               }

               PartyGamesGame var7 = var6.getGame();
               if (var7.q() && var7.v() instanceof MinecartRacingRound var8 && var8.b().d().a(var5)) {
                  var2.remove();
                  if (Materials.a(var5.getType())) {
                     for (PartyGamesGamer var10 : var7.getGamers()) {
                        if (!var10.f()) {
                           MinecartRacingGamer var11 = (MinecartRacingGamer)var10.o();
                           if (var5.getType() == Material.WOOL && var5.getData() == var11.b().a().a()) {
                              var10.a(LegacySounds.cj, 1.0F, 1.0F);
                              var11.a(var11.d() + var7.AAsBlockPartySettings().w());
                              break;
                           }
                        }
                     }

                     var7.b().add(var5.getState());
                     var5.getWorld().playEffect(var5.getLocation(), Effect.STEP_SOUND, var5.getType());
                     var5.setType(Material.AIR);
                  }
               }
               break;
            }
         }
      }
   }

   @EventHandler
   public void a(VehicleMoveEvent var1) {
      Location var2 = var1.getTo();
      Vehicle var3 = var1.getVehicle();
      if (!Locations.a(var1.getFrom(), var2) && var3.getPassenger() instanceof Player) {
         PartyGamesGamer var4 = this.a(var3.getPassenger(), PartyGamesGamer.class);
         if (var4 == null || var4.f()) {
            return;
         }

         PartyGamesGame var5 = var4.getGame();
         if (var5.q() && var5.v() instanceof MinecartRacingRound var6 && var6.b().e().a(var2)) {
            var6.h();
         }
      }
   }

   private int a(PartyGamesGame var1) {
      int var2 = 0;

      for (PartyGamesGamer var4 : var1.getGamers()) {
         if (var4.f() && var4.h().f()) {
            var2++;
         }
      }

      return var2;
   }

   @EventHandler
   public void c(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      if (var2 != null && !Locations.a(var1.getFrom(), var2)) {
         Player var3 = var1.getPlayer();
         PartyGamesGamer var4 = this.a(var3, PartyGamesGamer.class);
         if (var4 == null || var4.f()) {
            return;
         }

         PartyGamesGame var5 = var4.getGame();
         if (var5.q() && var5.v() instanceof ParkourRound var6) {
            ParkourGamer var14 = (ParkourGamer)var4.o();
            double var8 = Locations.b(var6.b().d(), var6.b().e().b());
            var14.a((int)(Locations.b(var3.getLocation(), var6.b().d()) / var8 * 100.0));
            if (var6.b().c().a(var2) && !var2.getBlock().isLiquid()) {
               if (var6.b().g().a(var2)) {
                  if (var14.d() == var6.b().d()) {
                     var4.a(LegacySounds.k, 1.0F, 1.0F);
                     var14.a(var3.getLocation());
                     var4.sendMessage(var5.e().aV());
                  }
               } else if (var6.b().e().a(var2)) {
                  var4.a(true);
                  var4.a(this.a.d().k(), "", "", 0, 0, 0);
                  var14.a(100);
                  var14.b(var14.b() + 1);
                  int var10 = this.a(var5);
                  if (var10 == var5.E().size()) {
                     var6.h();
                  } else if (var5.u() > 10 && var5.getGamers().size() > 3 && var10 == 3) {
                     var5.a(10);
                  }

                  var4.a(LegacySounds.C, 1.0F, 1.0F);
                  JavaPlugin var11 = var5.getManager().d().getPlugin();

                  for (PartyGamesGamer var13 : var5.getGamers()) {
                     var13.a(var5.e().aU(), var4);
                     if (!var13.f()) {
                        PlayerVisibility.a(var11, var13.toPlayer(), var5.getGamers(), var5.getGamers());
                     }
                  }
               }
            } else {
               var1.setTo(var14.d());
               var3.setFireTicks(0);
            }
         }
      }
   }

   @EventHandler
   public void c(EntityDamageEvent var1) {
      for (PartyGamesGame var3 : this.a.getSessions().d().values()) {
         if (var3.q() && var3.v() instanceof PigFishingRound var4 && var4.k().contains(var1.getEntity())) {
            var1.setDamage(0.0);
            break;
         }
      }
   }

   @EventHandler
   public void c(EntityDamageByEntityEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getDamager(), PartyGamesGamer.class);
      if (var2 != null && !var2.f()) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof PigFishingRound var4 && !var4.k().contains(var1.getEntity())) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void d(PlayerMoveEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f()) {
         PartyGamesGame var4 = var3.getGame();
         if (var4.q() && var4.v() instanceof PigFishingRound) {
            Location var5 = var1.getTo();
            if (var5 != null && !Locations.a(var1.getFrom(), var5)) {
               PigFishingGamer var6 = (PigFishingGamer)var3.o();
               if (!var6.b().d().a(var5)) {
                  var3.a(var6.b().b());
               }
            }
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleFlightEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f()) {
         PartyGamesGame var4 = var3.getGame();
         if (var4.q() && var4.v() instanceof PunchTheBatsRound) {
            var1.setCancelled(true);
            var2.setAllowFlight(false);
            var2.setFlying(false);
            var2.setVelocity(var2.getLocation().getDirection().multiply(1.3).setY(1));
            var2.playSound(var2.getLocation(), LegacySounds.aF, 1.0F, 1.0F);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void e(PlayerMoveEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f() && var1.getTo() != null) {
         PartyGamesGame var4 = var3.getGame();
         if (var4.q() && var4.v() instanceof PunchTheBatsRound) {
            Block var5 = var1.getFrom().getBlock().getRelative(BlockFace.DOWN);
            Block var6 = var1.getTo().getBlock().getRelative(BlockFace.DOWN);
            if (!var5.isEmpty() && var6.isEmpty()) {
               var2.setAllowFlight(true);
            }
         }
      }
   }

   @EventHandler
   public void d(EntityDamageByEntityEvent var1) {
      PartyGamesGamer var2 = this.a(var1.getDamager(), PartyGamesGamer.class);
      if (var2 != null && !var2.f()) {
         PartyGamesGame var3 = var2.getGame();
         if (var3.q() && var3.v() instanceof PunchTheBatsRound var4) {
            Entity var6 = var1.getEntity();
            if (var4.k().remove(var6)) {
               var1.setDamage(20.0);
               if (var3.e().aX().equals(var6.getCustomName())) {
                  var2.o().a(var2.o().a() + 1);
               } else if (var3.e().aY().equals(var6.getCustomName())) {
                  var2.o().a(var2.o().a() + 5);
               }

               var6.setCustomName(var3.e().aZ());
               if (var4.k().size() <= 40) {
                  var4.m();
               }
            }
         }
      }
   }

   private void a(FallingBlock var1, PartyGamesGamer var2, TrampolinoRound var3) {
      Player var4 = var2.toPlayer();
      String var5 = var1.getCustomName();
      if (var5 != null) {
         switch (var5) {
            case "BOOSTER":
               var4.setVelocity(new Vector(0, 3, 0));
               break;
            case "§a+1":
               var2.o().a(var2.o().a() + 1);
               break;
            case "§a+3":
               var2.o().a(var2.o().a() + 3);
               break;
            case "§c+10":
               var2.o().a(var2.o().a() + 10);
         }

         var1.remove();
         var2.a(LegacySounds.cj, 1.0F, 1.0F);
         if (var2.o().a() >= var2.getGame().AAsBlockPartySettings().u()) {
            var3.h();
         } else {
            var3.a(var5);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void f(PlayerMoveEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f()) {
         Location var4 = var1.getTo();
         PartyGamesGame var5 = var3.getGame();
         if (var5.q() && var5.v() instanceof TrampolinoRound var6 && var4 != null && !Locations.a(var1.getFrom(), var4)) {
            if (var6.b().c().a(var4)) {
               Block var12 = var4.getBlock();
               Block var8 = var12.getRelative(BlockFace.UP);
               ArmorStand var9 = (ArmorStand)var6.k().remove(var12);
               if (var9 != null) {
                  if (var9.getPassenger() instanceof FallingBlock) {
                     this.a((FallingBlock)var9.getPassenger(), var3, var6);
                  }

                  var9.remove();
               } else {
                  ArmorStand var10 = (ArmorStand)var6.k().remove(var8);
                  if (var10 != null) {
                     if (var10.getPassenger() instanceof FallingBlock) {
                        this.a((FallingBlock)var10.getPassenger(), var3, var6);
                     }

                     var10.remove();
                  }
               }

               Block var13 = var4.getBlock().getRelative(BlockFace.DOWN);
               if (var6.b().e().a(var13)) {
                  Vector var11 = var2.getEyeLocation().getDirection();
                  var11.setY(1.27);
                  var2.setVelocity(var11);
               }
            } else {
               var1.setTo(var6.b().d());
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void g(PlayerMoveEvent var1) {
      Player var2 = var1.getPlayer();
      PartyGamesGamer var3 = this.a(var2, PartyGamesGamer.class);
      if (var3 != null && !var3.f()) {
         Location var4 = var1.getTo();
         PartyGamesGame var5 = var3.getGame();
         if (var5.q() && var5.v() instanceof VolcanoRound var6 && var4 != null && !Locations.a(var1.getFrom(), var4)) {
            if (var6.b().c().a(var4)) {
               Block var9 = var4.getBlock().getRelative(BlockFace.DOWN);
               if (var6.b().e().a(var9) && var6.k().remove(var9)) {
                  var6.l().put(var9, 13);
               }
            } else {
               var1.setTo(var6.b().b());
               var3.a(true);

               for (PartyGamesGamer var8 : var5.getGamers()) {
                  if (!var8.f()) {
                     var8.o().a(var8.o().a() + 1);
                  }
               }

               if (var5.getGamers().a() <= 1) {
                  var6.h();
               }
            }
         }
      }
   }
}
