package ro.fr33styler.arcade.engine.scoreboard;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.scoreboard.sidebar.Sidebar;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class GameScoreboard {
   private Sidebar a;
   private ScoreboardObjective b;
   private final Scoreboard c = Bukkit.getScoreboardManager().getNewScoreboard();

   public void a(Player var1) {
      var1.setScoreboard(this.c);
   }

   public ScoreboardTeam a(String var1) {
      return new ScoreboardTeam(this.b(var1));
   }

   public Team b(String var1) {
      Team var2 = this.c.getTeam(var1);
      if (var2 == null) {
         var2 = this.c.registerNewTeam(var1);
      }

      return var2;
   }

   public Objective c(String var1) {
      return this.c.registerNewObjective(var1, "dummy", var1);
   }

   public Sidebar a(DefaultEngine var1) {
      if (this.a == null) {
         this.a = new Sidebar(this, var1);
      }

      return this.a;
   }

   public ScoreboardObjective a() {
      if (this.b == null) {
         this.b = new ScoreboardObjective(this.c("Below"), DisplaySlot.BELOW_NAME);
      }

      return this.b;
   }
}
