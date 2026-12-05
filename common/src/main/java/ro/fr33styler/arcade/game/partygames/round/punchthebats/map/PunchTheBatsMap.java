package ro.fr33styler.arcade.game.partygames.round.punchthebats.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PunchTheBatsMap extends PartyRoundMap {
   @Setting("spawn")
   private Location spawn;
   @Setting("bat-zone")
   private Cuboid batZone;

   public PunchTheBatsMap() {
      super(PartyRoundType.PUNCH_THE_BATS);
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Cuboid getBatZone() {
      return this.batZone;
   }

   public void setBatZone(Cuboid batZone2) {
      this.batZone = batZone2;
   }
}
