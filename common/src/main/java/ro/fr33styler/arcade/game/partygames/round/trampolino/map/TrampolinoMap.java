package ro.fr33styler.arcade.game.partygames.round.trampolino.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TrampolinoMap extends PartyRoundMap {
   @Setting("spawn")
   private Location spawn;
   @Setting("floor-zone")
   private Cuboid floorZone;

   public TrampolinoMap() {
      super(PartyRoundType.TRAMPOLINO);
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Cuboid getFloorZone() {
      return this.floorZone;
   }

   public void setFloorZone(Cuboid floorZone2) {
      this.floorZone = floorZone2;
   }
}
