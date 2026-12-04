package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.round;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.map.HoeHoeHoeMap;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.player.HoeHoeHoeGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.Material;

public class HoeHoeHoeRound extends PartyRound {
   private int d;

   public HoeHoeHoeRound(PartyGamesGame var1) {
      super(var1);
   }

   @Override
   public String a() {
      return this.c.e().az();
   }

   public HoeHoeHoeMap b() {
      return this.c.getMap().l();
   }

   @Override
   public PartyRoundGamer c() {
      return new HoeHoeHoeGamer(this.c.e(), null);
   }

   @Override
   public void f() {
      this.d = this.c.AAsBlockPartySettings().s();
      int var1 = 0;
      PartyGamesTeamColor[] var2 = PartyGamesTeamColor.values();

      for (PartyGamesGamer var4 : this.c.getGamers()) {
         if (var4.f()) {
            var4.a(this.b().b());
            var4.a(this.c());
         } else {
            var4.a(this.b().d());
            var4.a(new HoeHoeHoeGamer(this.c.e(), var2[var1++]));
         }

         var4.b(this.c.e().bg(), this.c);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.c.s().a(true);

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (!var2.f()) {
            var2.toPlayer().getInventory().setItem(0, new ItemBuilder(Material.DIAMOND_HOE, 0).a(this.c.e().aQ().a((HoeHoeHoeGamer)var2.o())).a());
         }
      }
   }

   @Override
   public void h() {
      super.h();
      this.c.s().a(false);
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         this.j();

         for (PartyGamesGamer var4 : this.c.getGamers()) {
            if (!var4.f()) {
               var4.a(this.c.getManager().d().k(), this.c.e().aR(), (HoeHoeHoeGamer)var4.o());
            }
         }

         this.c.s().a(this.c.e().aT().a(this));
      }

      super.a(var1);
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("countdown")) {
         return this.c.q() ? String.valueOf(this.d) : null;
      } else {
         return super.getVariable(var1);
      }
   }
}
