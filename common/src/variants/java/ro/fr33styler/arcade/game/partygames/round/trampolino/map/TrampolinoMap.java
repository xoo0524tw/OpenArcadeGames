package ro.fr33styler.arcade.game.partygames.round.trampolino.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TrampolinoMap extends PartyRoundMap {
   @Setting("spawn")
   private Location a;
   @Setting("floor-zone")
   private Cuboid b;

   public TrampolinoMap() {
      super(PartyRoundType.TRAMPOLINO);
   }

   public Location d() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Cuboid e() {
      return this.b;
   }

   public void b(Cuboid var1) {
      this.b = var1;
   }
}
