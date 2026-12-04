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
   private final Set<String> c = new HashSet<>();

   ScoreboardObjective(Objective var1, DisplaySlot var2) {
      this.a = var1;
      this.b = var2;
   }

   public void a(boolean var1) {
      this.a();
      if (var1) {
         this.a.setDisplaySlot(this.b);
      } else {
         this.a.setDisplaySlot(null);
      }
   }

   public void a(String var1) {
      this.a.setDisplayName(var1);
   }

   public void a(String var1, double var2) {
      this.a.getScore(var1).setScore(DoubleMath.roundToInt(var2, RoundingMode.HALF_UP));
      this.c.add(var1);
   }

   public void a() {
      Scoreboard var1 = this.a.getScoreboard();
      if (var1 != null) {
         this.c.forEach(var1::resetScores);
      }

      this.c.clear();
   }
}
