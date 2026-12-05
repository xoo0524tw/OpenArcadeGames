package ro.fr33styler.arcade.game.partygames.round.frozenfloor.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class FrozenFloorMap extends PartyRoundMap {
   @Setting("spawns")
   private List<Location> spawns = new ArrayList<>();
   @Setting("floor-zone")
   private Cuboid floorZone;

   public FrozenFloorMap() {
      super(PartyRoundType.FROZEN_FLOOR);
   }

   public List<Location> getSpawns() {
      return this.spawns;
   }

   public Cuboid getFloorZone() {
      return this.floorZone;
   }

   public void setFloorZone(Cuboid floorZone2) {
      this.floorZone = floorZone2;
   }
}
