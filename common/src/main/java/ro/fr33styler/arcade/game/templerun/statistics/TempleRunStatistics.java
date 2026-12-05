package ro.fr33styler.arcade.game.templerun.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;

import java.util.UUID;

public class TempleRunStatistics extends BaseGameStatistics {
   private int b;
   private int c;

   public TempleRunStatistics(TempleRunManager templeRunManager, UUID uuid, String text) {
      super(templeRunManager, uuid, text);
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

   @Override
   public String a(String text) {
      if (text.equals("stats_attempts")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("stats_coins_collected") ? String.valueOf(this.c) : super.a(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("attempts")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("coins_collected") ? String.valueOf(this.c) : super.getVariable(text);
      }
   }
}
