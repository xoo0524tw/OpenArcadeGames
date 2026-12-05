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

   public MiniWallsStatistics(MiniWallsManager miniWallsManager, UUID uuid, String text) {
      super(miniWallsManager, uuid, text);
   }

   public int d() {
      return this.b;
   }

   public void e(int index) {
      this.b = index;
   }

   public int e() {
      return this.c;
   }

   public void f(int index) {
      this.c = index;
   }

   public int f() {
      return this.d;
   }

   public void g(int index) {
      this.d = index;
   }

   public int g() {
      return this.e;
   }

   public void h(int index) {
      this.e = index;
   }

   public int h() {
      return this.f;
   }

   public void i(int index) {
      this.f = index;
   }

   public int i() {
      return this.g;
   }

   public void j(int index) {
      this.g = index;
   }

   private MiniWallsTeamContext j() {
      DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.getUUID());
      if (defaultUser == null) {
         return null;
      } else {
         return defaultUser.getGamer() instanceof MiniWallsGamer var2 ? var2.getTeamContext() : null;
      }
   }

   @Override
   public String a(String text) {
      return switch (text) {
         case "team" -> {
            MiniWallsTeamContext miniWallsTeamContext = this.j();
            yield miniWallsTeamContext == null ? "" : miniWallsTeamContext.getDisplayName();
         }
         case "team_color" -> {
            MiniWallsTeamContext miniWallsTeamContext2 = this.j();
            yield miniWallsTeamContext2 == null ? "" : miniWallsTeamContext2.getChatColor().toString();
         }
         case "stats_kills" -> String.valueOf(this.c);
         case "stats_final_kills" -> String.valueOf(this.d);
         case "stats_deaths" -> String.valueOf(this.b);
         case "stats_arrows_shot" -> String.valueOf(this.e);
         case "stats_withers_killed" -> String.valueOf(this.f);
         case "stats_withers_damage" -> String.valueOf(this.g);
         default -> super.a(text);
      };
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "kills" -> String.valueOf(this.c);
         case "final_kills" -> String.valueOf(this.d);
         case "deaths" -> String.valueOf(this.b);
         case "arrows_shot" -> String.valueOf(this.e);
         case "withers_killed" -> String.valueOf(this.f);
         case "withers_damage" -> String.valueOf(this.g);
         default -> super.getVariable(text);
      };
   }

   public void a(MiniWallsTeamMember miniWallsTeamMember) {
      this.a(this.getWins() + miniWallsTeamMember.getWins());
      if (miniWallsTeamMember.getWins() > 0) {
         this.d(this.getCurrentWinStreak() + 1);
         if (this.getWinStreak() < this.getCurrentWinStreak()) {
            this.c(this.getCurrentWinStreak());
         }
      } else if (miniWallsTeamMember.getLoses() > 0) {
         this.d(0);
      }

      this.b(this.getLoses() + miniWallsTeamMember.getLoses());
      this.b = this.b + miniWallsTeamMember.r();
      this.c = this.c + miniWallsTeamMember.s();
      this.d = this.d + miniWallsTeamMember.t();
      this.e = this.e + miniWallsTeamMember.u();
      this.f = this.f + miniWallsTeamMember.w();
      this.g = this.g + miniWallsTeamMember.v();
   }
}
