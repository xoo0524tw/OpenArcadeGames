package ro.fr33styler.arcade.game.tnttag.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class TNTTagMap extends BaseGameMap {
   @Setting("spawn")
   private Location spawn;
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("spectator")
   private Location spectator;

   @Override
   public String getMode() {
      return "TNTTag";
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Cuboid getPlayZone() {
      return this.playZone;
   }

   public void setPlayZone(Cuboid playZone2) {
      this.playZone = playZone2;
   }

   public Location getSpectator() {
      return this.spectator;
   }

   public void setSpectator(Location spectator2) {
      this.spectator = spectator2;
   }
}
