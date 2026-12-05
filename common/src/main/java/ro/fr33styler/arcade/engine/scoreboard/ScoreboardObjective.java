package ro.fr33styler.arcade.engine.scoreboard;

import com.google.common.math.DoubleMath;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardObjective {
   private final Objective objective;
   private final DisplaySlot displaySlot;
   private final Set<String> set = new HashSet<>();

   ScoreboardObjective(Objective objective, DisplaySlot displaySlot) {
      this.objective = objective;
      this.displaySlot = displaySlot;
   }

   public void setVisible(boolean flag) {
      this.clear();
      if (flag) {
         this.objective.setDisplaySlot(this.displaySlot);
      } else {
         this.objective.setDisplaySlot(null);
      }
   }

   public void setDisplayName(String text) {
      this.objective.setDisplayName(text);
   }

   public void setScore(String text, double doubleVal) {
      this.objective.getScore(text).setScore(DoubleMath.roundToInt(doubleVal, RoundingMode.HALF_UP));
      this.set.add(text);
   }

   public void clear() {
      Scoreboard scoreboard = this.objective.getScoreboard();
      if (scoreboard != null) {
         this.set.forEach(scoreboard::resetScores);
      }

      this.set.clear();
   }
}
