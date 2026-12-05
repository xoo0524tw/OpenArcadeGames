package ro.fr33styler.arcade.game.prophunt.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PropHuntMap extends BaseGameMap {
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("seeker-spawn")
   private Location seekerSpawn;
   @Setting("seeker-grace-spawn")
   private Location seekerGraceSpawn;
   @Setting("tool-spawns")
   private List<Location> toolSpawns = new ArrayList<>();
   @Setting("block-spawns")
   private List<Location> blockSpawns = new ArrayList<>();

   @Override
   public String getMode() {
      return "PropHunt";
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

   public Location getSeekerSpawn() {
      return this.seekerSpawn;
   }

   public void setSeekerSpawn(Location seekerSpawn2) {
      this.seekerSpawn = seekerSpawn2;
   }

   public Location getSeekerGraceSpawn() {
      return this.seekerGraceSpawn;
   }

   public void setSeekerGraceSpawn(Location seekerGraceSpawn2) {
      this.seekerGraceSpawn = seekerGraceSpawn2;
   }

   public List<Location> getToolSpawns() {
      return this.toolSpawns;
   }

   public List<Location> getBlockSpawns() {
      return this.blockSpawns;
   }
}
