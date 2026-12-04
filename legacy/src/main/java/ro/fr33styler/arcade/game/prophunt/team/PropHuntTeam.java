package ro.fr33styler.arcade.game.prophunt.team;

import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;

import java.util.ArrayList;
import java.util.List;

public class PropHuntTeam {
   private final String a;
   private final ScoreboardTeam b;
   private final List<PropHuntGamer> c = new ArrayList<>();

   public PropHuntTeam(String var1, GameScoreboard var2) {
      this.a = var1;
      this.b = var2.a(var1);
   }

   public String a() {
      return this.a;
   }

   public ScoreboardTeam b() {
      return this.b;
   }

   public List<PropHuntGamer> c() {
      return this.c;
   }

   public void d() {
      this.b.a();
      this.c.clear();
   }
}
