package ro.fr33styler.arcade.game.partygames.round.frozenfloor.player;

import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

public class FrozenFloorGamer extends PartyRoundGamer implements Context {
   private int shots;
   private PartyGamesGamer gamer;
   private long lastShotTimestamp = System.currentTimeMillis();

   public int getShots() {
      return this.shots;
   }

   public void setShots(int index) {
      this.shots = index;
   }

   public PartyGamesGamer getLastAttacker() {
      return this.gamer;
   }

   public void setGamer(PartyGamesGamer gamer2) {
      this.gamer = gamer2;
   }

   public long getLastShotTimestamp() {
      return this.lastShotTimestamp;
   }

   public void setLastShotTimestamp(long longVal) {
      this.lastShotTimestamp = longVal;
   }

   public String getVariable(String text) {
      return text.equals("shots") ? String.valueOf(this.shots) : null;
   }
}
