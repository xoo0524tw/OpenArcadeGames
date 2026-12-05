package ro.fr33styler.arcade.game.splegg.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.splegg.SpleggManager;

import java.util.UUID;

public class SpleggStatistics extends BaseGameStatistics {
   private int b;
   private int c;

   public SpleggStatistics(SpleggManager spleggManager, UUID uuid, String text) {
      super(spleggManager, uuid, text);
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
      if (text.equals("stats_blocks_hit")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("stats_eggs_fired") ? String.valueOf(this.c) : super.a(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("blocks_hit")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("eggs_fired") ? String.valueOf(this.c) : super.getVariable(text);
      }
   }
}
