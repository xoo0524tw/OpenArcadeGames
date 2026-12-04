package ro.fr33styler.arcade.game.partygames.shared.parkour.player;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.text.Context;

public class ParkourGamer extends PartyRoundGamer implements Context {
   private int a;
   private boolean b;
   private Location c;

   public int b() {
      return this.a;
   }

   public void b(int var1) {
      this.a = var1;
   }

   public boolean c() {
      return this.b;
   }

   public Location d() {
      return this.c;
   }

   public void a(Location var1) {
      this.c = var1;
   }
}
