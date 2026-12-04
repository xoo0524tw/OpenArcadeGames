package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;

public abstract class PartyRound implements Context {
   protected int a;
   protected List<PartyGamesGamer> b;
   protected final PartyGamesGame c;

   protected PartyRound(PartyGamesGame var1) {
      this.c = var1;
   }

   public abstract String a();

   public abstract PartyRoundMap b();

   public abstract PartyRoundGamer c();

   public List<PartyGamesGamer> d() {
      return this.b;
   }

   protected List<Text> e() {
      return this.c.e().bt();
   }

   public void f() {
      this.b = new ArrayList<>(this.c.E());
      this.b().c().b(var1 -> var1.addPluginChunkTicket(this.c.getManager().d().getPlugin()));
      this.c.s().setTitle(this.c.e().aL().a(this.c));
      this.c.s().setVisible(true);
      this.c.getGamers().a(this.e());
   }

   public void g() {
      this.c.s().setVisible(false);
   }

   public void h() {
      this.j();
      if (!this.b.isEmpty()) {
         PartyGamesGamer var1 = this.b.get(0);
         var1.c(var1.m() + 3);
      }

      if (this.b.size() > 1) {
         PartyGamesGamer var3 = this.b.get(1);
         var3.c(var3.m() + 2);
      }

      if (this.b.size() > 2) {
         PartyGamesGamer var4 = this.b.get(2);
         var4.c(var4.m() + 1);
      }

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         var2.a(this.c.e().bu());
      }

      this.c.E().sort(Comparator.comparingInt(PartyGamesGamer::m).reversed());
      this.c.a(3);
      this.c.d(false);
      this.c.c(true);
      this.c.getGamers().a(this.c.e().bw());
   }

   public void i() {
      this.b = null;
      this.a = 0;

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (var2.f()) {
            if (var2.h().f()) {
               var2.a(false);
            }
         } else {
            Players.a(var2);
            var2.o().a(var2);
         }
      }

      this.b().c().b(var1 -> var1.removePluginChunkTicket(this.c.getManager().d().getPlugin()));
   }

   protected void j() {
      this.b.sort(Comparator.comparingInt(PartyGamesGamer::n).reversed());
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "left" -> String.valueOf(this.c.getGamers().a());
         case "elapsed" -> String.valueOf(this.a);
         case "first" -> !this.b.isEmpty() ? this.b.get(0).p() : null;
         case "second" -> this.b.size() > 1 ? this.b.get(1).p() : null;
         case "third" -> this.b.size() > 2 ? this.b.get(2).p() : null;
         case "first_score" -> !this.b.isEmpty() ? String.valueOf(this.b.get(0).o().a()) : null;
         case "second_score" -> this.b.size() > 1 ? String.valueOf(this.b.get(1).o().a()) : null;
         case "third_score" -> this.b.size() > 2 ? String.valueOf(this.b.get(2).o().a()) : null;
         default -> null;
      };
   }

   public Boolean getCondition(String var1) {
      return switch (var1) {
         case "FIRST" -> !this.b.isEmpty();
         case "SECOND" -> this.b.size() > 1;
         case "THIRD" -> this.b.size() > 2;
         default -> null;
      };
   }

   public void a(long var1) {
      if (var1 % 20L == 0L) {
         this.a++;
         this.c.getGamers().a(this.e());
      }
   }
}
