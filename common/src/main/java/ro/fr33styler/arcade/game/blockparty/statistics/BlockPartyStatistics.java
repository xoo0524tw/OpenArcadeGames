package ro.fr33styler.arcade.game.blockparty.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;

import java.util.UUID;

public class BlockPartyStatistics extends BaseGameStatistics {
   private int b;

   public BlockPartyStatistics(BlockPartyManager blockPartyManager, UUID uuid, String text) {
      super(blockPartyManager, uuid, text);
   }

   public int d() {
      return this.b;
   }

   public void e(int index) {
      this.b = index;
   }

   @Override
   public String a(String text) {
      return text.equals("stats_points") ? String.valueOf(this.b) : super.a(text);
   }

   @Override
   public String getVariable(String text) {
      return text.equals("points") ? String.valueOf(this.b) : super.getVariable(text);
   }
}
