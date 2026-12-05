package ro.fr33styler.arcade.game.partygames.shared.parkour.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class ParkourMap extends PartyRoundMap {
   @Setting("spawn")
   private Location spawn;
   @Setting("barrier-zone")
   private Cuboid barrierZone;
   @Setting("finish-zone")
   private Cuboid finishZone;
   @Setting("checkpoint-zone")
   private Cuboid checkpointZone;

   public ParkourMap(PartyRoundType partyRoundType) {
      super(partyRoundType);
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Cuboid getFinishZone() {
      return this.finishZone;
   }

   public void setFinishZone(Cuboid finishZone2) {
      this.finishZone = finishZone2;
   }

   public Cuboid getBarrierZone() {
      return this.barrierZone;
   }

   public void setBarrierZone(Cuboid barrierZone2) {
      this.barrierZone = barrierZone2;
   }

   public Cuboid getCheckpointZone() {
      return this.checkpointZone;
   }

   public void setCheckpointZone(Cuboid checkpointZone2) {
      this.checkpointZone = checkpointZone2;
   }
}
