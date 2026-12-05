package ro.fr33styler.arcade.game.partygames.round.pigfishing.player;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;

public class PigFishingGamer extends PartyRoundGamer {
   private final PigFishingLane pigFishingLane;

   public PigFishingGamer(PigFishingLane pigFishingLane2) {
      this.pigFishingLane = pigFishingLane2;
   }

   public PigFishingLane getPigFishingLane() {
      return this.pigFishingLane;
   }
}
