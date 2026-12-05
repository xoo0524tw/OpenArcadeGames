package ro.fr33styler.arcade.game.splegg.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class SpleggMap extends BaseGameMap {
   @Setting("spawn")
   private List<Location> spawn = new ArrayList<>();
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;

   @Override
   public String getMode() {
      return "Splegg";
   }

   public List<Location> getSpawn() {
      return this.spawn;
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
