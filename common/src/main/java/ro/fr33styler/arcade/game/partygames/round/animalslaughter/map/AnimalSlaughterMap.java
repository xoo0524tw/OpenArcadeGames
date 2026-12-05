package ro.fr33styler.arcade.game.partygames.round.animalslaughter.map;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class AnimalSlaughterMap extends PartyRoundMap {
   @Setting("spawn")
   private Location spawn;

   public AnimalSlaughterMap() {
      super(PartyRoundType.ANIMAL_SLAUGHTER);
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }
}
