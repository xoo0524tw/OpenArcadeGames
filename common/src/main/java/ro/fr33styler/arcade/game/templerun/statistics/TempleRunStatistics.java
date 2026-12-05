package ro.fr33styler.arcade.game.templerun.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.templerun.TempleRunManager;

import java.util.UUID;

public class TempleRunStatistics extends BaseGameStatistics {
   private int attempts;
   private int coinsCollected;

   public TempleRunStatistics(TempleRunManager templeRunManager, UUID uuid, String text) {
      super(templeRunManager, uuid, text);
   }

   public int getAttempts() {
      return this.attempts;
   }

   public void setAttempts(int index) {
      this.attempts = index;
   }

   public int getCoinsCollected() {
      return this.coinsCollected;
   }

   public void setCoinsCollected(int index) {
      this.coinsCollected = index;
   }

   @Override
   public String resolvePlaceholder(String text) {
      if (text.equals("stats_attempts")) {
         return String.valueOf(this.attempts);
      } else {
         return text.equals("stats_coins_collected") ? String.valueOf(this.coinsCollected) : super.resolvePlaceholder(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("attempts")) {
         return String.valueOf(this.attempts);
      } else {
         return text.equals("coins_collected") ? String.valueOf(this.coinsCollected) : super.getVariable(text);
      }
   }
}
