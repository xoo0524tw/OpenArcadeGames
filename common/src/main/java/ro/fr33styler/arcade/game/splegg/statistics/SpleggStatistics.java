package ro.fr33styler.arcade.game.splegg.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.splegg.SpleggManager;

import java.util.UUID;

public class SpleggStatistics extends BaseGameStatistics {
   private int blocksHit;
   private int eggsFired;

   public SpleggStatistics(SpleggManager spleggManager, UUID uuid, String text) {
      super(spleggManager, uuid, text);
   }

   public int getBlocksHit() {
      return this.blocksHit;
   }

   public void setBlocksHit(int index) {
      this.blocksHit = index;
   }

   public int getEggsFired() {
      return this.eggsFired;
   }

   public void setEggsFired(int index) {
      this.eggsFired = index;
   }

   @Override
   public String resolvePlaceholder(String text) {
      if (text.equals("stats_blocks_hit")) {
         return String.valueOf(this.blocksHit);
      } else {
         return text.equals("stats_eggs_fired") ? String.valueOf(this.eggsFired) : super.resolvePlaceholder(text);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("blocks_hit")) {
         return String.valueOf(this.blocksHit);
      } else {
         return text.equals("eggs_fired") ? String.valueOf(this.eggsFired) : super.getVariable(text);
      }
   }
}
