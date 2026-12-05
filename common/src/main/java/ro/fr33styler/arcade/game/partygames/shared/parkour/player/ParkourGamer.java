package ro.fr33styler.arcade.game.partygames.shared.parkour.player;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.text.Context;

public class ParkourGamer extends PartyRoundGamer implements Context {
   private int finishRank;
   private boolean finished;
   private Location location;

   public int getFinishRank() {
      return this.finishRank;
   }

   public void setFinishRank(int index) {
      this.finishRank = index;
   }

   public boolean isFinished() {
      return this.finished;
   }

   public Location getLocation() {
      return this.location;
   }

   public void setLocation(Location location2) {
      this.location = location2;
   }
}
