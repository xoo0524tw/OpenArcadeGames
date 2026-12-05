package ro.fr33styler.arcade.game.partygames.round.minecartracing.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import java.util.LinkedHashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MinecartRacingMap extends PartyRoundMap {
   @Setting("break-zone")
   private Cuboid breakZone;
   @Setting("finish-zone")
   private Cuboid finishZone;
   @Setting("colors-data")
   private Map<String, MinecartRacingLane> colorsData = new LinkedHashMap<>();

   public MinecartRacingMap() {
      super(PartyRoundType.MINECART_RACING);
   }

   public Cuboid getBreakZone() {
      return this.breakZone;
   }

   public void setBreakZone(Cuboid breakZone2) {
      this.breakZone = breakZone2;
   }

   public Cuboid getFinishZone() {
      return this.finishZone;
   }

   public void setFinishZone(Cuboid finishZone2) {
      this.finishZone = finishZone2;
   }

   public Map<String, MinecartRacingLane> getColorsData() {
      return this.colorsData;
   }
}
