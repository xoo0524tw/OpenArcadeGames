package ro.fr33styler.arcade.game.quake.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.quake.QuakeManager;

import java.util.UUID;

public class QuakeStatistics extends BaseGameStatistics {
   private int b;
   private int c;

   public QuakeStatistics(QuakeManager var1, UUID var2, String var3) {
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
      if (var1.equals("stats_kills")) {
         return String.valueOf(this.b);
      } else {
         return var1.equals("stats_deaths") ? String.valueOf(this.c) : super.a(var1);
      }
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("kills")) {
         return String.valueOf(this.b);
      } else {
         return var1.equals("deaths") ? String.valueOf(this.c) : super.getVariable(var1);
      }
   }
}
