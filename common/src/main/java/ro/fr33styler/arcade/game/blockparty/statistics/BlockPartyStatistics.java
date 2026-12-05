package ro.fr33styler.arcade.game.blockparty.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;

import java.util.UUID;

public class BlockPartyStatistics extends BaseGameStatistics {
   private int points;

   public BlockPartyStatistics(BlockPartyManager blockPartyManager, UUID uuid, String text) {
      super(blockPartyManager, uuid, text);
   }

   public int getPoints() {
      return this.points;
   }

   public void setPoints(int index) {
      this.points = index;
   }

   @Override
   public String resolvePlaceholder(String text) {
      return text.equals("stats_points") ? String.valueOf(this.points) : super.resolvePlaceholder(text);
   }

   @Override
   public String getVariable(String text) {
      return text.equals("points") ? String.valueOf(this.points) : super.getVariable(text);
   }
}
