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
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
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

public class MiniWallsPlayingPhase implements Phase {
   private final MiniWallsGame a;

   public MiniWallsPlayingPhase(MiniWallsGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.b(this.a.AAsBlockPartySettings().o());
      this.a.a((MiniWallsGamer[])this.a.getGamers().a(new MiniWallsGamer[this.a.getGamers().size()]));
      this.a.getMap().e().b(var1 -> var1.addPluginChunkTicket(this.a.getManager().d().getPlugin()));
      this.b();
      this.a.k().a().a(true);
      this.a.k().a().a(this.a.e().bx());

      for (MiniWallsTeamContext var4 : this.a.D()) {
         if (!var4.j().isEmpty()) {
            Wither var5 = this.a.getManager().B().a(var4.g().c(), var2 -> {
               MiniWallsGamer var3 = (MiniWallsGamer)this.a.getGamers().a(var2);
               return var3 != null && !var3.f() && var3.x() == var4;
            }, () -> {
               for (MiniWallsGamer var2 : var4.j()) {
                  var2.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 2.0F);
               }
            });
            var5.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(100.0);
            var4.a(var5);
            Hologram var6 = new Hologram(var5.getLocation().add(0.0, 1.8, 0.0));
            var4.a(var6);
            this.a.o().a(var6);
         }

         for (MiniWallsGamer var9 : var4.j()) {
            var9.a(var4);
            Player var7 = var9.toPlayer();
            Players.a(this.a.getManager().d().k(), var7);
            var7.teleport(var4.g().b());
            var9.l().a(var9, true);
            var4.d().a(var7.getName());
            var9.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
            var9.sendTitle(this.a.e().by().a(var9), "", 0, 80, 0);
            var7.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
            var7.getEquipment()
               .setHelmet(new ItemBuilder(Material.LEATHER_HELMET).a(var4.g().a().b()).a(true).a(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).a());
            var7.getEquipment()
               .setChestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).a(var4.g().a().b()).a(true).a(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).a());
            var7.getEquipment()
               .setLeggings(new ItemBuilder(Material.LEATHER_LEGGINGS).a(var4.g().a().b()).a(true).a(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).a());
            var7.getEquipment().setBoots(new ItemBuilder(Material.DIAMOND_BOOTS).a(true).a(new ItemFlag[]{ItemFlag.HIDE_UNBREAKABLE}).a());
         }
      }

      this.a.getMap().e().a(var1 -> {
         if (!var1.isEmpty() && !this.a.a(var1, 0, false)) {
            this.a.r().a(var1);
         }
      });
   }

   private void b() {
      List<MiniWallsGamer> var1 = this.a.getGamers().d();
      int var2 = Math.max(2, (var1.size() - 1) / (this.a.getMap().getMaximumPlayers() / 4) + 1);
      int var3 = Math.max(1, var1.size() / var2);
      int var4 = var1.size() % var2;
      MiniWallsTeamContext[] var5 = new MiniWallsTeamContext[var2];
      System.arraycopy(this.a.D(), 0, var5, 0, var2);

      for (MiniWallsGamer var7 : var1) {
         MiniWallsTeamContext var8 = var7.y();
         if (var8 != null) {
            var8.b(var8.c() + 1);
         }
      }

      Arrays.sort(var5, Comparator.comparingInt(MiniWallsTeamContext::c).reversed().thenComparingInt(MiniWallsTeamContext::b));

      for (int var11 = 0; var11 < var5.length; var11++) {
         var5[var11].a(var11);
      }

      Randoms.b(var5);
      this.b(var5, var1, var3, var4);
      Collections.shuffle(var1);
      this.a(var5, var1, var3, var4);

      for (MiniWallsTeamContext var9 : var5) {
         int var10 = var9.a() < var4 ? var3 + 1 : var3;

         while (!var1.isEmpty() && var9.j().size() < var10) {
            var9.j().add((MiniWallsGamer)var1.remove(var1.size() - 1));
         }
      }
   }

   private void a(MiniWallsTeamContext[] var1, List<MiniWallsGamer> var2, int var3, int var4) {
      Iterator var5 = var2.iterator();

      while (var5.hasNext()) {
         MiniWallsGamer var6 = (MiniWallsGamer)var5.next();
         MiniWallsTeamContext var7 = var6.y();
         if (var7 != null) {
            int var8 = var7.a() < var4 ? var3 + 1 : var3;
            if (var1.length > var7.a() && var7.j().size() < var8) {
               var7.j().add(var6);
               var5.remove();
            }

            var6.b((ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext)null);
         }
      }
   }

   private void b(MiniWallsTeamContext[] var1, List<MiniWallsGamer> var2, int var3, int var4) {
      HashMap<UUID, List<MiniWallsGamer>> var5 = new HashMap<>();

      for (MiniWallsGamer var7 : var2) {
         Party var8 = var7.d();
         if (var8 != null && var8.size() > 1) {
            var5.computeIfAbsent(var8.getLeader(), var0 -> new ArrayList<>()).add(var7);
         }
      }

      Iterator var13 = var5.entrySet().iterator();

      while (var13.hasNext()) {
         Entry var14 = (Entry)var13.next();
         MiniWallsGamer var16 = (MiniWallsGamer)this.a.getGamers().a((UUID)var14.getKey());
         if (var16 != null && var16.y() != null) {
            MiniWallsTeamContext var9 = var16.y();
            int var10 = var9.a() < var4 ? var3 + 1 : var3;
            if (var1.length > var9.a() && this.a(var2, (List<MiniWallsGamer>)var14.getValue(), var9, var10)) {
               var13.remove();
            }
         }
      }

      for (Entry var17 : var5.entrySet()) {
         for (MiniWallsTeamContext var12 : var1) {
            if (this.a(var2, (List<MiniWallsGamer>)var17.getValue(), var12, var12.a() < var4 ? var3 + 1 : var3)) {
               Randoms.b(var1);
               break;
            }
         }
      }
   }

   private boolean a(List<MiniWallsGamer> var1, List<MiniWallsGamer> var2, MiniWallsTeamContext var3, int var4) {
      if (var4 - var3.j().size() >= var2.size()) {
         var3.j().addAll(var2);
         var1.removeAll(var2);
         return true;
      } else {
         return false;
      }
   }

   public void stop() {
      this.a.o().a();
      this.a.z().forEach(Entity::remove);
      this.a.z().clear();
      this.a.a(0);
      this.a.r().a();
      this.a.s().clear();
      this.a.a(MiniWallsStage.WALLS_FALL);
      this.a.k().a().a(false);

      for (MiniWallsTeamContext var4 : this.a.D()) {
         if (var4.k()) {
            var4.h().remove();
         }

         var4.a((org.bukkit.entity.Wither)null);
         var4.a((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);

         for (MiniWallsGamer var6 : var4.j()) {
            var4.d().b(var6.toPlayer().getName());
         }

         var4.j().clear();
         var4.b(0);
      }

      this.a.A().forEach((var1, var2) -> {
         this.a.getManager().getSessions().e().remove(var1);
         this.a.getManager().a(var1, var2);
      });
      this.a.A().clear();
      this.a.getMap().e().b(var1 -> var1.removePluginChunkTicket(this.a.getManager().d().getPlugin()));
      this.a.a(this.a.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.a.getManager().F().g();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   private void c() {
      for (MiniWallsTeamContext var4 : this.a.D()) {
         if (var4.k()) {
            ChatColor var5 = var4.g().a().c();
            double var6 = Math.max(0L, Math.min(100L, Math.round(var4.h().getHealth())));
            String var8 = var5 + Strings.a('█', var5.getChar(), '7', 10, var6 / 100.0) + " " + var5 + var6 + "%";
            var4.i().a(this.a.getManager().d().k(), new String[]{var8, this.a.e().bz().a(var4)});
            var4.j().forEach(var2 -> var2.sendActionBar(this.a.e().bw().a(var2) + var8));
         } else {
            var4.j().forEach(var1 -> var1.b(this.a.e().bv()));
         }
      }
   }

   private void d() {
      if (this.a.B() <= 0) {
         this.a.b(15);
         this.a.a(this.a.getPhaseLifecycle().getEnding());

         for (MiniWallsGamer var2 : this.a.getGamers()) {
            var2.sendTitle(this.a.e().bh(), "", 20, 80, 20);
         }
      }
   }

   private void e() {
      if (this.a.B() > 0) {
         if (this.a.B() <= 5) {
            for (MiniWallsGamer var2 : this.a.getGamers()) {
               var2.a(Sound.BLOCK_NOTE_BLOCK_HAT, 1.0F, 1.0F);
               var2.sendTitle("", this.a.e().av().a(this.a), 0, 40, 0);
            }
         }
      } else {
         for (Cuboid var5 : this.a.getMap().g()) {
            var5.a(var2x -> {
               this.a.b().add(var2x.getState());
               var2x.setType(Material.AIR);
               if (var2x.getY() == var5.b().getBlockY()) {
                  Block var3 = var2x.getRelative(BlockFace.DOWN);
                  if (var3.getType() == Material.DIRT) {
                     var3.setType(Material.GRASS_BLOCK);
                  }
               }
            });
         }

         for (MiniWallsGamer var6 : this.a.getGamers()) {
            var6.a(Sound.ENTITY_WITHER_DEATH, 1.0F, 1.0F);
            var6.sendTitle("", this.a.e().aw(), 0, 35, 10);
         }

         this.a.a(MiniWallsStage.MID_GAME);
         this.a.b(this.a.AAsBlockPartySettings().p());
      }
   }

   private void f() {
      if (this.a.B() > 0) {
         if (this.a.B() % 2 != 0) {
            return;
         }

         for (MiniWallsTeamContext var4 : this.a.D()) {
            if (var4.k()) {
               Wither var5 = var4.h();
               if (this.a.AAsBlockPartySettings().r() && var5.getHealth() >= 2.0) {
                  var5.setHealth(var5.getHealth() - 1.0);
               }

               double var6 = 0.0;
               MiniWallsGamer var8 = null;
               Location var9 = var5.getLocation();

               for (MiniWallsGamer var11 : this.a.getGamers()) {
                  if (var11.x() != var4) {
                     Player var12 = var11.toPlayer();
                     double var13 = var5.getLocation().distanceSquared(var12.getLocation());
                     if (!var11.f() && var13 <= 115.6 && (var8 == null || var6 > var13) && var5.hasLineOfSight(var12)) {
                        var8 = var11;
                        var6 = var13;
                     }
                  }
               }

               if (var8 != null) {
                  Location var15 = var8.toPlayer().getLocation();
                  Vector var16 = var15.subtract(var9.getX(), var9.getY(), var9.getZ()).toVector().normalize();
                  var5.getWorld().playSound(var5.getLocation(), Sound.ENTITY_WITHER_SHOOT, 1.0F, 1.0F);
                  this.a.getManager().B().a(var5, var16.multiply(this.a.AAsBlockPartySettings().t()), var2 -> {
                     MiniWallsGamer var3 = (MiniWallsGamer)this.a.getGamers().a(var2);
                     return var3 != null && !var3.f() && var3.x() != var4;
                  });
               }
            }
         }
      } else {
         this.a.E();
         if (this.a.getPhase() == this.a.getPhaseLifecycle().getPlaying()) {
            this.a();
         }
      }
   }

   public void a() {
      this.a.b(this.a.AAsBlockPartySettings().q());
      this.a.a(MiniWallsStage.DEATH_MATCH);

      for (MiniWallsTeamContext var4 : this.a.D()) {
         if (var4.k()) {
            var4.h().remove();
            this.a.o().b(var4.i());
            var4.a((ro.fr33styler.arcade.engine.display.hologram.Hologram)null);
         }

         for (MiniWallsGamer var6 : var4.j()) {
            Player var7 = var6.toPlayer();
            var7.getInventory().addItem(new ItemStack[]{new ItemStack(Material.COMPASS)});
            var7.playSound(var7.getLocation(), Sound.ENTITY_WITHER_DEATH, 1.0F, 1.0F);
            var6.sendTitle(this.a.e().aJ(), this.a.e().aK(), 5, 40, 5);
         }
      }

      this.a.A().forEach((var1, var2) -> {
         if (var2.a().j().isEmpty()) {
            var2.b(1);
         }

         this.a.getManager().getSessions().e().remove(var1);
         this.a.getManager().a(var1, var2);
      });
      this.a.A().clear();
      this.a.E();
   }

   private void g() {
      double var1 = this.a.r().b() / (1.0 + (this.a.B() - 2) * 4.0);
      this.a.a(this.a.p() + var1);

      while (this.a.p() >= 1.0) {
         for (Block var4 : this.a.r().c()) {
            this.a.b().add(var4.getState());
            if (this.a.q() > 0) {
               this.a.a(this.a.q() - 1);
            } else {
               this.a.a(Randoms.a().nextInt(50, 60));
               Location var5 = var4.getLocation();
               var4.getWorld().spawnFallingBlock(var5.add(0.5, 0.5, 0.5), var4.getBlockData());
               this.a.getGamers().forEach(var1x -> var1x.toPlayer().playSound(var5, Sound.BLOCK_SNOW_STEP, 1.0F, 1.0F));
            }

            var4.setType(Material.AIR, false);
         }

         this.a.a(this.a.p() - 1.0);
      }
   }

   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         if (this.a.u() == MiniWallsStage.DEATH_MATCH) {
            this.d();
         } else {
            this.c();
         }

         if (this.a.u() == MiniWallsStage.WALLS_FALL) {
            this.e();
         } else if (this.a.u() == MiniWallsStage.MID_GAME) {
            this.f();
         }

         for (MiniWallsGamer var4 : this.a.getGamers()) {
            Player var5 = var4.toPlayer();
            this.a.o().b(var5);
            var4.a(this.a.e().bC(), var4);
            this.a.k().a().a(var5.getName(), Math.ceil(var5.getHealth()));
            if (this.a.u() == MiniWallsStage.DEATH_MATCH && !var4.g()) {
               MiniWallsGamer var6 = var4.A();
               if (var6 != null) {
                  var5.setCompassTarget(var6.toPlayer().getLocation());
               }
            }
         }

         this.a.b(this.a.B() - 1);
      }

      if (this.a.u() == MiniWallsStage.DEATH_MATCH) {
         if (var1 % 5L == 0L) {
            this.g();
         }

         if (var1 % 20L == 0L) {
            Iterator var7 = this.a.s().entrySet().iterator();

            while (var7.hasNext()) {
               Entry var9 = (Entry)var7.next();
               if ((Integer)var9.getValue() > 0) {
                  var9.setValue((Integer)var9.getValue() - 1);
               } else {
                  ((Block)var9.getKey()).setType(Material.AIR);
                  var7.remove();
               }
            }
         }
      }

      for (MiniWallsGamer var10 : this.a.getGamers()) {
         var10.b(var1);
      }
   }
}
