package ro.fr33styler.arcade.game.partygames.round.pigfishing.map;

import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PigFishingMap extends PartyRoundMap {
   @Setting("pig-spawn")
   private Location a;
   @Setting("colors-data")
   private Map<String, PigFishingLane> b = new LinkedHashMap<>();

   public PigFishingMap() {
      super(PartyRoundType.PIG_FISHING);
   }

   public Location d() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Map<String, PigFishingLane> e() {
      return this.b;
   }
}
