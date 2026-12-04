package ro.fr33styler.arcade.game.quake.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class QuakeMap extends BaseGameMap {
   @Setting("spawns")
   private List<Location> a = new ArrayList<>();
   @Setting("spectator")
   private Location b;
   @Setting("play-zone")
   private Cuboid c;

   @Override
   public String a() {
      return "Quake";
   }

   public List<Location> e() {
      return this.a;
   }

   public Location f() {
      return this.b;
   }

   public void b(Location var1) {
      this.b = var1;
   }

   public Cuboid g() {
      return this.c;
   }

   public void b(Cuboid var1) {
      this.c = var1;
   }
}
