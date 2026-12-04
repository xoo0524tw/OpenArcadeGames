package ro.fr33styler.arcade.game.templerun.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TempleRunMap extends BaseGameMap {
   @Setting("spawn")
   private Location a;
   @Setting("spectator")
   private Location b;
   @Setting("play-zone")
   private Cuboid c;
   @Setting("finish-zone")
   private Cuboid d;
   @Setting("coin-locations")
   private List<Location> e = new ArrayList<>();

   @Override
   public String a() {
      return "TempleRun";
   }

   public Location e() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Location f() {
      return this.b;
   }

   public void c(Location var1) {
      this.b = var1;
   }

   public Cuboid g() {
      return this.c;
   }

   public void b(Cuboid var1) {
      this.c = var1;
   }

   public Cuboid h() {
      return this.d;
   }

   public void c(Cuboid var1) {
      this.d = var1;
   }

   public List<Location> i() {
      return this.e;
   }
}
