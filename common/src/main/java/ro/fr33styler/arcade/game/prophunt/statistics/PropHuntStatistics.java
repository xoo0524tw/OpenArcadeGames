package ro.fr33styler.arcade.game.prophunt.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;

import java.util.UUID;

public class PropHuntStatistics extends BaseGameStatistics {
   private int hiderWins;
   private int seekerWins;

   public PropHuntStatistics(PropHuntManager propHuntManager, UUID uuid, String text) {
      super(propHuntManager, uuid, text);
   }

   public int getHiderWins() {
      return this.hiderWins;
   }

   public void setHiderWins(int index) {
      this.hiderWins = index;
   }

   public int getSeekerWins() {
      return this.seekerWins;
   }

   public void setSeekerWins(int index) {
      this.seekerWins = index;
   }

   @Override
   public String resolvePlaceholder(String text) {
      if (text.equals("stats_hider_wins")) {
         return String.valueOf(this.hiderWins);
      } else {
         return text.equals("stats_seeker_wins") ? String.valueOf(this.seekerWins) : super.resolvePlaceholder(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("hider_wins")) {
         return String.valueOf(this.hiderWins);
      } else {
         return text.equals("seeker_wins") ? String.valueOf(this.seekerWins) : super.getVariable(text);
      }
   }
}
