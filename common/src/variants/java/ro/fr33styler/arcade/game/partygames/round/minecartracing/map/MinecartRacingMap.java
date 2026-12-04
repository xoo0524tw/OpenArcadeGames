package ro.fr33styler.arcade.game.partygames.round.minecartracing.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import java.util.LinkedHashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class MinecartRacingMap extends PartyRoundMap {
   @Setting("break-zone")
   private Cuboid a;
   @Setting("finish-zone")
   private Cuboid b;
   @Setting("colors-data")
   private Map<String, MinecartRacingLane> c = new LinkedHashMap<>();

   public MinecartRacingMap() {
      super(PartyRoundType.MINECART_RACING);
   }

   public Cuboid d() {
      return this.a;
   }

   public void b(Cuboid var1) {
      this.a = var1;
   }

   public Cuboid e() {
      return this.b;
   }

   public void c(Cuboid var1) {
      this.b = var1;
   }

   public Map<String, MinecartRacingLane> f() {
      return this.c;
   }
}
