package ro.fr33styler.arcade.game.prophunt.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;

import java.util.UUID;

public class PropHuntStatistics extends BaseGameStatistics {
   private int b;
   private int c;

   public PropHuntStatistics(PropHuntManager propHuntManager, UUID uuid, String text) {
      super(propHuntManager, uuid, text);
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
      if (text.equals("stats_hider_wins")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("stats_seeker_wins") ? String.valueOf(this.c) : super.a(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("hider_wins")) {
         return String.valueOf(this.b);
      } else {
         return text.equals("seeker_wins") ? String.valueOf(this.c) : super.getVariable(text);
      }
   }
}
