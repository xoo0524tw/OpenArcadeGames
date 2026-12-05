package ro.fr33styler.arcade.engine.scoreboard;

import com.google.common.math.DoubleMath;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardObjective {
   private final Objective a;
   private final DisplaySlot b;
   private final Set<String> set = new HashSet<>();

   ScoreboardObjective(Objective objective, DisplaySlot displaySlot) {
      this.a = objective;
      this.b = displaySlot;
   }

   public void a(boolean flag) {
      this.a();
      if (flag) {
         this.a.setDisplaySlot(this.b);
      } else {
         this.a.setDisplaySlot(null);
      }
   }

   public void a(String text) {
      this.a.setDisplayName(text);
   }

   public void a(String text, double doubleVal) {
      this.a.getScore(text).setScore(DoubleMath.roundToInt(doubleVal, RoundingMode.HALF_UP));
      this.set.add(text);
   }

   public void a() {
      Scoreboard scoreboard = this.a.getScoreboard();
      if (scoreboard != null) {
         this.set.forEach(scoreboard::resetScores);
      }

      this.set.clear();
   }
}
