package ro.fr33styler.arcade.game.blockparty.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;

import java.util.UUID;

public class BlockPartyStatistics extends BaseGameStatistics {
   private int b;

   public BlockPartyStatistics(BlockPartyManager var1, UUID var2, String var3) {
      super(var1, var2, var3);
   }

   public int d() {
      return this.b;
   }

   public void e(int var1) {
      this.b = var1;
   }

   @Override
   public String a(String var1) {
      return var1.equals("stats_points") ? String.valueOf(this.b) : super.a(var1);
   }

   @Override
   public String getVariable(String var1) {
      return var1.equals("points") ? String.valueOf(this.b) : super.getVariable(var1);
   }
}
