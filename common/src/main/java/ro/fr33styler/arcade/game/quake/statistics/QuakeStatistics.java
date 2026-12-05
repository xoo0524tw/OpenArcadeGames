package ro.fr33styler.arcade.game.quake.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.quake.QuakeManager;

import java.util.UUID;

public class QuakeStatistics extends BaseGameStatistics {
   private int kills;
   private int deaths;

   public QuakeStatistics(QuakeManager quakeManager, UUID uuid, String text) {
      super(quakeManager, uuid, text);
   }

   public int getKills() {
      return this.kills;
   }

   public void setKills(int index) {
      this.kills = index;
   }

   public int getDeaths() {
      return this.deaths;
   }

   public void setDeaths(int index) {
      this.deaths = index;
   }

   @Override
   public String resolvePlaceholder(String text) {
      if (text.equals("stats_kills")) {
         return String.valueOf(this.kills);
      } else {
         return text.equals("stats_deaths") ? String.valueOf(this.deaths) : super.resolvePlaceholder(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("kills")) {
         return String.valueOf(this.kills);
      } else {
         return text.equals("deaths") ? String.valueOf(this.deaths) : super.getVariable(text);
      }
   }
}
