package ro.fr33styler.arcade.game.partygames.shared.parkour.player;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.text.Context;

public class ParkourGamer extends PartyRoundGamer implements Context {
   private int a;
   private boolean b;
   private Location location;

   public int b() {
      return this.a;
   }

   public void b(int index) {
      this.a = index;
   }

   public boolean c() {
      return this.b;
   }

   public Location getLocation() {
      return this.location;
   }

   public void setLocation(Location location2) {
      this.location = location2;
   }
}
