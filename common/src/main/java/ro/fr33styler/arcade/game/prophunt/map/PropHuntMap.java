package ro.fr33styler.arcade.game.prophunt.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PropHuntMap extends BaseGameMap {
   @Setting("spectator")
   private Location a;
   @Setting("play-zone")
   private Cuboid b;
   @Setting("seeker-spawn")
   private Location c;
   @Setting("seeker-grace-spawn")
   private Location d;
   @Setting("tool-spawns")
   private List<Location> e = new ArrayList<>();
   @Setting("block-spawns")
   private List<Location> f = new ArrayList<>();

   @Override
   public String a() {
      return "PropHunt";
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

   public Location h() {
      return this.d;
   }

   public void d(Location var1) {
      this.d = var1;
   }

   public List<Location> i() {
      return this.e;
   }

   public List<Location> j() {
      return this.f;
   }
}
