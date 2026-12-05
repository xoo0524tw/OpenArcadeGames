package ro.fr33styler.arcade.game.bomblobbers.config;

import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class BombLobbersTeamSettings implements Configuration {
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("spawns")
   private List<Location> spawns = new ArrayList<>();

   public Cuboid getPlayZone() {
      return this.playZone;
   }

   public void setPlayZone(Cuboid playZone2) {
      this.playZone = playZone2;
   }

   public List<Location> getSpawns() {
      return this.spawns;
   }
}
