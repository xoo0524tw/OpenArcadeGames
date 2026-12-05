package ro.fr33styler.arcade.game.templerun.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TempleRunMap extends BaseGameMap {
   @Setting("spawn")
   private Location spawn;
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("finish-zone")
   private Cuboid finishZone;
   @Setting("coin-locations")
   private List<Location> coinLocations = new ArrayList<>();

   @Override
   public String getMode() {
      return "TempleRun";
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Location getSpectator() {
      return this.spectator;
   }

   public void setSpectator(Location spectator2) {
      this.spectator = spectator2;
   }

   public Cuboid getPlayZone() {
      return this.playZone;
   }

   public void setPlayZone(Cuboid playZone2) {
      this.playZone = playZone2;
   }

   public Cuboid getFinishZone() {
      return this.finishZone;
   }

   public void setFinishZone(Cuboid finishZone2) {
      this.finishZone = finishZone2;
   }

   public List<Location> getCoinLocations() {
      return this.coinLocations;
   }
}
