package ro.fr33styler.arcade.game.partygames.round.pigfishing.map;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PigFishingMap extends PartyRoundMap {
   @Setting("pig-spawn")
   private Location pigSpawn;
   @Setting("colors-data")
   private Map<String, PigFishingLane> colorsData = new LinkedHashMap<>();

   public PigFishingMap() {
      super(PartyRoundType.PIG_FISHING);
   }

   public Location getPigSpawn() {
      return this.pigSpawn;
   }

   public void setPigSpawn(Location pigSpawn2) {
      this.pigSpawn = pigSpawn2;
   }

   public Map<String, PigFishingLane> getColorsData() {
      return this.colorsData;
   }
}
