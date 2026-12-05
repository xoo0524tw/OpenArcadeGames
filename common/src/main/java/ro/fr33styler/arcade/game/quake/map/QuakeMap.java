package ro.fr33styler.arcade.game.quake.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class QuakeMap extends BaseGameMap {
   @Setting("spawns")
   private List<Location> spawns = new ArrayList<>();
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;

   @Override
   public String getMode() {
      return "Quake";
   }

   public List<Location> getSpawns() {
      return this.spawns;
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
}
