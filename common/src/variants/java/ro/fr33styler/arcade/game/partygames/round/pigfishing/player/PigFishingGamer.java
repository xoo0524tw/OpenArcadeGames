package ro.fr33styler.arcade.game.partygames.round.pigfishing.player;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;

public class PigFishingGamer extends PartyRoundGamer {
   private final PigFishingLane a;

   public PigFishingGamer(PigFishingLane var1) {
      this.a = var1;
   }

   public PigFishingLane b() {
      return this.a;
   }
}
