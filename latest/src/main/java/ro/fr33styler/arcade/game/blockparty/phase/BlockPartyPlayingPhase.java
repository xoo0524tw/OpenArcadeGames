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
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class BlockPartyPlayingPhase implements Phase {
   private int a;
   private int b;
   private double c;
   private final BlockPartyGame d;

   public BlockPartyPlayingPhase(BlockPartyGame var1) {
      this.d = var1;
   }

   public void start() {
      this.d.a((BlockPartyGamer[])this.d.getGamers().a(new BlockPartyGamer[this.d.getGamers().size()]));
      this.d.getMap().h().a(var1x -> this.d.b().add(var1x.getState()));
      BlockPartyFloorPattern var1 = BlockPartyFloorPattern.a(this.d.getMap().h());
      if (var1 == null) {
         this.d.getGamers().a("The floor is not made of colored terracotta!");
         this.d.getPhase().stop();
      } else {
         this.d.a(var1.d());
         if (this.d.getManager().G() != null) {
            this.d.a(new BlockPartyMusic(this.d.getManager().G()));
         }

         this.d.p().setTitle(this.d.e().af());
         int var2 = 0;
         List var3 = this.d.getMap().e();

         for (BlockPartyGamer var5 : this.d.getGamers()) {
            var5.a((Location)var3.get(var2++ % var3.size()));
            this.d.p().addPlayer(var5.toPlayer());
            this.d.q().a(var5.toPlayer().getName());
            if (this.d.B() != null && var5.o()) {
               this.d.B().a(var5.toPlayer());
            }

            var5.k();
            var5.toPlayer().setGameMode(GameMode.SURVIVAL);
            var5.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 2.0F);
            var5.sendTitle(this.d.e().am(), this.d.e().an(), 0, 100, 20);
            var5.toPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, false, false, false));
         }

         this.a = 7;
         this.c = this.d.AAsBlockPartySettings().q();
         this.d.a(0);
         this.d.c(true);
         this.d.b(false);
         Collections.shuffle(this.d.z());
      }
   }

   public void stop() {
      this.d.p().removeAll();
      this.d.q().a();
      if (this.d.x() != null) {
         this.d.x().a(this.d.y());
      }

      if (this.d.B() != null) {
         this.d.B().a();
         this.d.a((ro.fr33styler.arcade.game.blockparty.music.BlockPartyMusic)null);
      }

      this.d.a(this.d.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.d.getManager().F().g();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "round" -> String.valueOf(this.d.w());
         case "rounds" -> this.d.AAsBlockPartySettings().p() ? "∞" : String.valueOf(this.d.F());
         case "speed" -> Strings.a(this.c, 1);
         case "power_up_color" -> BlockPartyBlockHologram.a[Randoms.a().nextInt(BlockPartyBlockHologram.a.length)].toString();
         default -> null;
      };
   }

   public void onTick(long var1) {
      if (var1 % 10L == 0L) {
         Cuboid var3 = this.d.getMap().h();
         Location var4 = Locations.d(var3.b(), var3.c());
         var3.a().spawnParticle(Particle.FIREWORKS_SPARK, var4, 50, var3.d(), 2.0, var3.f(), 0.0);
      }

      if (var1 % 20L == 0L) {
         if (this.d.D()) {
            if (this.a > 0) {
               this.a--;
            } else if (!this.d.AAsBlockPartySettings().p() && this.d.w() == this.d.F()) {
               this.d.G();
            } else {
               this.d.a(this.d.w() + 1);
               this.d.c(false);
               if (this.c > 0.5 && this.d.w() % 2 == 0) {
                  this.c = this.c - this.d.AAsBlockPartySettings().r();
               }

               this.b = (int)(this.c * 20.0);

               for (BlockPartyGamer var15 : this.d.getGamers()) {
                  if (!var15.f()) {
                     ItemStack var20 = new ItemBuilder(this.d.AAsBlockPartyDyeColor().a(this.d.AAsBlockPartySettings().s()))
                        .a(this.d.AAsBlockPartyDyeColor().b(this.d.e()))
                        .a();
                     var15.toPlayer().getInventory().setItem(4, var20);
                  }
               }
            }
         } else if (this.d.C()) {
            if (this.a > 0) {
               this.a--;
            } else {
               this.a = 2;
               this.d.c(true);
               this.d.b(false);
               BlockPartyFloorPattern var8 = this.d.w() > this.d.z().size()
                  ? (BlockPartyFloorPattern)Randoms.a(this.d.z())
                  : (BlockPartyFloorPattern)this.d.z().get(this.d.w() - 1);
               BlockPartyDyeColor[] var14 = BlockPartyDyeColor.values();
               if (this.d.AAsBlockPartySettings().u()) {
                  Randoms.b(var14);
               }

               var8.a(this.d.getManager().d().k(), this.d.getMap().h(), var14, this.d.AAsBlockPartySettings().s());
               this.d.a(var14[var8.d().ordinal()]);
               if (this.d.B() != null) {
                  this.d.B().a(true);
               }

               if (this.d.AAsBlockPartySettings().t() && this.c >= 2.0 && Randoms.a().nextFloat() <= 0.3) {
                  int var5 = Randoms.a().nextInt(var8.a());
                  int var6 = Randoms.a().nextInt(var8.b());
                  Block var7 = this.d.getMap().h().b().getBlock().getRelative(var5, 1, var6);
                  this.d.a(new BlockPartyBlockHologram(var7, new Hologram(var7.getLocation().add(0.5, 1.3, 0.5))));
                  this.d.y().a(this.d.x().hologram());
                  var7.setType(Material.JUKEBOX);
               }

               this.d.p().setTitle(this.d.e().ai());

               for (BlockPartyGamer var22 : this.d.getGamers()) {
                  var22.sendActionBar(this.d.e().ai());
                  if (!var22.f()) {
                     var22.toPlayer().getInventory().setItem(4, null);
                     if (this.d.getMap().h().b().getY() > var22.toPlayer().getLocation().getY()) {
                        var22.r();
                     } else {
                        var22.a(this.d.e().ak());
                        var22.c(var22.m() + 1);
                     }
                  }
               }

               this.d.G();
            }
         }

         if (this.d.w() > 0 && this.d.getPhase() == this.d.getPhaseLifecycle().getPlaying()) {
            if (this.d.x() != null) {
               List var10 = TextRenderer.a(this.d.e().bl(), this);
               this.d.x().hologram().a(this.d.getManager().d().k(), var10);
            }

            for (BlockPartyGamer var16 : this.d.getGamers()) {
               this.d.y().b(var16.toPlayer());
               var16.a(this.d.e().bn(), var16);
            }
         }
      }

      if (!this.d.D() && !this.d.C()) {
         if (this.b > 0) {
            if (this.b % 10 == 0) {
               String var12 = this.d.AAsBlockPartyDyeColor().a(this.d.e()) + "█".repeat(Math.max(1, (this.b + 10) / 20));
               String var17 = var12 + "   §r§l" + this.d.AAsBlockPartyDyeColor().b(this.d.e()).toUpperCase() + "   " + var12;
               this.d.p().setTitle(var17);

               for (BlockPartyGamer var23 : this.d.getGamers()) {
                  var23.sendActionBar(var17);
                  if (this.b == 60) {
                     var23.a(Sound.BLOCK_NOTE_BLOCK_HARP, 1.0F, 1.0F);
                     var23.a(Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
                  } else if (this.b == 40) {
                     var23.a(Sound.BLOCK_NOTE_BLOCK_HARP, 1.0F, 0.8F);
                     var23.a(Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 0.8F);
                  } else if (this.b == 20) {
                     var23.a(Sound.BLOCK_NOTE_BLOCK_HARP, 1.0F, 0.6F);
                     var23.a(Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 0.6F);
                  }
               }
            }

            this.b--;
         } else {
            this.d.p().setTitle(this.d.e().aj());

            for (BlockPartyGamer var18 : this.d.getGamers()) {
               var18.sendActionBar(this.d.e().aj());
               var18.a(Sound.ENTITY_ENDER_DRAGON_FLAP, 1.0F, 1.0F);
            }

            if (this.d.x() != null) {
               this.d.x().a(this.d.y());
            }

            this.d.getMap().h().a(var1x -> {
               if (BlockPartyDyeColor.a(var1x.getType()) != this.d.AAsBlockPartyDyeColor()) {
                  this.d.getManager().d().k().a(var1x, Material.AIR);
               }
            });
            this.a = 2;
            this.d.b(true);
            if (this.d.B() != null) {
               this.d.B().a(false);
            }
         }
      }
   }
}
