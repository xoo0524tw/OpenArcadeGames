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
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import ro.fr33styler.arcade.api.engine.text.Context;

public class AvalancheRound extends PartyRound {
   private int d;
   private int e = 1;
   private int f;
   private final Set<Block> g = new HashSet<>();
   private final List<Snowball> h = new ArrayList<>();

   public AvalancheRound(PartyGamesGame var1) {
      super(var1);
   }

   @Override
   public String a() {
      return this.c.e().ax();
   }

   public AvalancheMap b() {
      return this.c.getMap().j();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   protected List<Text> e() {
      return this.c.e().bq();
   }

   @Override
   public void f() {
      this.f = 8;

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (var2.f()) {
            var2.a(this.b().b());
         } else {
            var2.a(this.b().d());
         }

         var2.a(this.c());
         var2.b(this.c.e().bf(), this.c);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.s().setVisible(true);
      if (this.c.getGamers().a() <= 1) {
         this.h();
      }
   }

   @Override
   public void h() {
      this.h.forEach(Entity::remove);
      this.h.clear();
      this.g.forEach(var0 -> var0.setType(Material.AIR));
      this.g.clear();
      this.c.s().setVisible(false);
      if (this.e > 10) {
         this.c.a().add(GameAction.DAMAGE);
         this.c.a().add(GameAction.ATTACK);
      }

      super.h();
   }

   @Override
   public void i() {
      this.e = 1;
      this.d = 0;
      super.i();
   }

   @Override
   public String getVariable(String var1) {
      return switch (var1) {
         case "wave" -> String.valueOf(this.e);
         case "countdown" -> this.c.q() ? String.valueOf(this.f) : null;
         case "safe_points" -> String.valueOf(this.g.size());
         default -> super.getVariable(var1);
      };
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         if (this.d == 0) {
            if (this.f == 8) {
               this.f = 3;
               int var3 = 1;
               if (this.e < 7) {
                  var3 = 4;
                  this.f = 9 - this.e;
               } else if (this.e < 9) {
                  var3 = 10 - this.e;
               }

               this.g.forEach(var0 -> var0.setType(Material.AIR));
               this.g.clear();

               while (this.g.size() < var3) {
                  Block var4 = this.b().e().b().getBlock();
                  Block var5 = this.b().e().c().getBlock();
                  int var6 = Randoms.a().nextInt(var4.getX(), var5.getX());
                  int var7 = Randoms.a().nextInt(var4.getZ(), var5.getZ());
                  Block var8 = this.b().e().a().getBlockAt(var6, var5.getY() + 4, var7);
                  if (this.g.add(var8)) {
                     var8.setType(Material.OAK_SLAB);
                     var8.getWorld().playEffect(var8.getLocation(), Effect.STEP_SOUND, var8.getType());
                  }
               }

               for (PartyGamesGamer var14 : this.c.getGamers()) {
                  var14.a(this.c.e().aP(), this);
                  if (this.e == 10) {
                     var14.sendMessage(this.c.e().aO());
                  }
               }

               if (this.e == 10) {
                  this.c.a().remove(GameAction.DAMAGE);
                  this.c.a().remove(GameAction.ATTACK);
               }
            }

            if (this.f > 0) {
               if (this.f < 4) {
                  this.c.getGamers().forEach(var0 -> var0.a(Sound.BLOCK_NOTE_BLOCK_HAT, 1.0F, 1.0F));
               }

               this.c.s().setTitle(this.c.e().aN().a(this));
               this.f--;
            } else {
               this.d = 1;
               this.f = 1;
               this.b().e().a(var1x -> {
                  Location var2 = var1x.getLocation().add(0.5, 20 + Randoms.a().nextInt(0, 5), 0.5);
                  if (var2.getBlock().isEmpty()) {
                     this.h.add((Snowball)var1x.getWorld().spawn(var2, Snowball.class));
                  }
               });
            }
         } else if (this.d == 1) {
            if (this.f > 0) {
               this.f--;
            } else {
               this.e++;
               this.d = 0;
               this.h.clear();
               this.f = 8;

               for (PartyGamesGamer var13 : this.c.getGamers()) {
                  Player var15 = var13.toPlayer();
                  Block var16 = var15.getLocation().getBlock();
                  if (!var13.f()) {
                     int var17 = this.b().e().c().getBlockY() + 4;
                     if (!this.g.contains(var15.getWorld().getBlockAt(var16.getX(), var17, var16.getZ()))) {
                        var13.a(true);
                        var15.teleport(this.b().b());
                        var15.playEffect(EntityEffect.HURT);

                        for (PartyGamesGamer var9 : this.c.getGamers()) {
                           if (!var9.f()) {
                              var9.o().a(var9.o().a() + 1);
                           }
                        }

                        if (this.c.getGamers().a() <= 1) {
                           this.h();
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      if (this.d == 1 && var1 % 5L == 0L) {
         Context var11 = Contexts.a((ConditionProvider) var2 -> var2.equals("COVER") ? var1 % 10L == 0L : null);
         this.c.s().setTitle(this.c.e().aM().a(var11));
      }

      super.a(var1);
   }
}
