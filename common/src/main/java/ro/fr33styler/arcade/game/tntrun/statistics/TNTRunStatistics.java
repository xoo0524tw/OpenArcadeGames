package ro.fr33styler.arcade.game.tntrun.statistics;

import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;

import java.util.UUID;

public class TNTRunStatistics extends BaseGameStatistics {
   public TNTRunStatistics(TNTRunManager tNTRunManager, UUID uuid, String text) {
      super(tNTRunManager, uuid, text);
   }
}
