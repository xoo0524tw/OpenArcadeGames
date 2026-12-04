package ro.fr33styler.arcade.game.miniwalls.statistics;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;

import java.util.UUID;

public class MiniWallsStatistics extends BaseGameStatistics {
   private int b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;

   public MiniWallsStatistics(MiniWallsManager var1, UUID var2, String var3) {
      super(var1, var2, var3);
   }

   public int d() {
      return this.b;
   }

   public void e(int var1) {
      this.b = var1;
   }

   public int e() {
      return this.c;
   }

   public void f(int var1) {
      this.c = var1;
   }

   public int f() {
      return this.d;
   }

   public void g(int var1) {
      this.d = var1;
   }

   public int g() {
      return this.e;
   }

   public void h(int var1) {
      this.e = var1;
   }

   public int h() {
      return this.f;
   }

   public void i(int var1) {
      this.f = var1;
   }

   public int i() {
      return this.g;
   }

   public void j(int var1) {
      this.g = var1;
   }

   private MiniWallsTeamContext j() {
      DefaultUser var1 = (DefaultUser)this.a.d().getUsers().a(this.getUUID());
      if (var1 == null) {
         return null;
      } else {
         return var1.getGamer() instanceof MiniWallsGamer var2 ? var2.x() : null;
      }
   }

   @Override
   public String a(String var1) {
      return switch (var1) {
         case "team" -> {
            MiniWallsTeamContext var5 = this.j();
            yield var5 == null ? "" : var5.f();
         }
         case "team_color" -> {
            MiniWallsTeamContext var4 = this.j();
            yield var4 == null ? "" : var4.e().toString();
         }
         case "stats_kills" -> String.valueOf(this.c);
         case "stats_final_kills" -> String.valueOf(this.d);
         case "stats_deaths" -> String.valueOf(this.b);
         case "stats_arrows_shot" -> String.valueOf(this.e);
         case "stats_withers_killed" -> String.valueOf(this.f);
         case "stats_withers_damage" -> String.valueOf(this.g);
         default -> super.a(var1);
      };
   }

   @Override
   public String getVariable(String var1) {
      return switch (var1) {
         case "kills" -> String.valueOf(this.c);
         case "final_kills" -> String.valueOf(this.d);
         case "deaths" -> String.valueOf(this.b);
         case "arrows_shot" -> String.valueOf(this.e);
         case "withers_killed" -> String.valueOf(this.f);
         case "withers_damage" -> String.valueOf(this.g);
         default -> super.getVariable(var1);
      };
   }

   public void a(MiniWallsTeamMember var1) {
      this.a(this.getWins() + var1.getWins());
      if (var1.getWins() > 0) {
         this.d(this.getCurrentWinStreak() + 1);
         if (this.getWinStreak() < this.getCurrentWinStreak()) {
            this.c(this.getCurrentWinStreak());
         }
      } else if (var1.getLoses() > 0) {
         this.d(0);
      }

      this.b(this.getLoses() + var1.getLoses());
      this.b = this.b + var1.r();
      this.c = this.c + var1.s();
      this.d = this.d + var1.t();
      this.e = this.e + var1.u();
      this.f = this.f + var1.w();
      this.g = this.g + var1.v();
   }
}
