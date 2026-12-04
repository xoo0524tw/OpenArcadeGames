package ro.fr33styler.arcade.game.tntrun.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TNTRunMap extends BaseGameMap {
   @Setting("spawn")
   private Location a;
   @Setting("play-zone")
   private Cuboid b;
   @Setting("spectator")
   private Location c;

   @Override
   public String a() {
      return "TNTRun";
   }

   public Location e() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Cuboid f() {
      return this.b;
   }

   public void b(Cuboid var1) {
      this.b = var1;
   }

   public Location g() {
      return this.c;
   }

   public void c(Location var1) {
      this.c = var1;
   }
}
