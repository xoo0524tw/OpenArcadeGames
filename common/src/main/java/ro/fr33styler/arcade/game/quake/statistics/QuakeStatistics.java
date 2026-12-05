package ro.fr33styler.arcade.game.quake.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.quake.QuakeManager;

import java.util.UUID;

public class QuakeStatistics extends BaseGameStatistics {
   private int b;
   private int c;

   public QuakeStatistics(QuakeManager quakeManager, UUID uuid, String text) {
      super(quakeManager, uuid, text);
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
      if (text.equals("stats_kills")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("stats_deaths") ? String.valueOf(this.c) : super.a(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("kills")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("deaths") ? String.valueOf(this.c) : super.getVariable(text);
      }
   }
}
