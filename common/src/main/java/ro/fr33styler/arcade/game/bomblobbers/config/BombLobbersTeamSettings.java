package ro.fr33styler.arcade.game.bomblobbers.config;

import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class BombLobbersTeamSettings implements Configuration {
   @Setting("play-zone")
   private Cuboid a;
   @Setting("spawns")
   private List<Location> b = new ArrayList<>();

   public Cuboid a() {
      return this.a;
   }

   public void a(Cuboid var1) {
      this.a = var1;
   }

   public List<Location> b() {
      return this.b;
   }
}
