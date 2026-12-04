package ro.fr33styler.arcade.game.partygames.shared.parkour.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class ParkourMap extends PartyRoundMap {
   @Setting("spawn")
   private Location a;
   @Setting("barrier-zone")
   private Cuboid b;
   @Setting("finish-zone")
   private Cuboid c;
   @Setting("checkpoint-zone")
   private Cuboid d;

   public ParkourMap(PartyRoundType var1) {
      super(var1);
   }

   public Location d() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Cuboid e() {
      return this.c;
   }

   public void b(Cuboid var1) {
      this.c = var1;
   }

   public Cuboid f() {
      return this.b;
   }

   public void c(Cuboid var1) {
      this.b = var1;
   }

   public Cuboid g() {
      return this.d;
   }

   public void d(Cuboid var1) {
      this.d = var1;
   }
}
