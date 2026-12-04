package ro.fr33styler.arcade.game.prophunt.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;

import java.util.UUID;

public class PropHuntStatistics extends BaseGameStatistics {
   private int b;
   private int c;

   public PropHuntStatistics(PropHuntManager var1, UUID var2, String var3) {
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

   @Override
   public String a(String var1) {
      if (var1.equals("stats_hider_wins")) {
         return String.valueOf(this.b);
      } else {
         return var1.equals("stats_seeker_wins") ? String.valueOf(this.c) : super.a(var1);
      }
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("hider_wins")) {
         return String.valueOf(this.b);
      } else {
         return var1.equals("seeker_wins") ? String.valueOf(this.c) : super.getVariable(var1);
      }
   }
}
