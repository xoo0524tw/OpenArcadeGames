package ro.fr33styler.arcade.game.partygames.round.punchthebats.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.map.PunchTheBatsMap;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class PunchTheBatsRound extends PartyRound {
   private final Vector d = new Vector(0, 0, 0);
   private int e;
   private final Set<Entity> f = new HashSet<>();

   public PunchTheBatsRound(PartyGamesGame var1) {
      super(var1);
   }

   public Set<Entity> k() {
      return this.f;
   }

   @Override
   public String a() {
      return this.c.e().aE();
   }

   public PunchTheBatsMap b() {
      return this.c.getMap().q();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      this.e = this.c.AAsBlockPartySettings().p();

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (var2.f()) {
            var2.a(this.b().b());
         } else {
            var2.a(this.b().d());
         }

         var2.a(this.c());
         var2.b(this.c.e().bj(), this.c);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.s().setVisible(true);
      this.c.a().remove(GameAction.ATTACK);
      this.m();
   }

   @Override
   public void h() {
      super.h();
      this.c.s().setVisible(false);
      this.f.forEach(Entity::remove);
      this.f.clear();
      this.c.a().add(GameAction.ATTACK);
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         if (this.e <= 0) {
            this.h();
            return;
         }

         this.e--;
         this.j();
         this.c.s().setTitle(this.c.e().ba().a(this));
      }

      super.a(var1);
   }

   public void m() {
      for (int var1 = 0; var1 < 60; var1++) {
         Cuboid var2 = this.b().e();
         int var3 = var2.b().getBlockX();
         int var4 = var2.b().getBlockY();
         int var5 = var2.b().getBlockZ();
         int var6 = var2.c().getBlockX();
         int var7 = var2.c().getBlockY();
         int var8 = var2.c().getBlockZ();
         int var9 = var6 > var3 ? Randoms.a().nextInt(var3, var6) : var3;
         int var10 = var7 > var4 ? Randoms.a().nextInt(var4, var7) : var4;
         int var11 = var8 > var5 ? Randoms.a().nextInt(var5, var8) : var5;
         this.f.add(var2.a().spawn(new Location(var2.a(), var9, var10, var11), Bat.class, var1x -> {
            var1x.setVelocity(this.d);
            var1x.setCustomNameVisible(true);
            if (Randoms.a().nextFloat() > 0.1) {
               var1x.setCustomName(this.c.e().aX());
            } else {
               var1x.setCustomName(this.c.e().aY());
            }
         }));
      }
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("countdown")) {
         return this.c.q() ? String.valueOf(this.e) : null;
      } else {
         return super.getVariable(var1);
      }
   }
}
