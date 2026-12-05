package ro.fr33styler.arcade.game.blockparty.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class BlockPartyMap extends BaseGameMap {
   @Setting("spawns")
   private List<Location> spawns = new ArrayList<>();
   @Setting("spectator")
   private Location spectator;
   @Setting("play-zone")
   private Cuboid playZone;
   @Setting("floor-zone")
   private Cuboid floorZone;
   @Setting("floors")
   private List<BlockPartyFloorPattern> floors = new ArrayList<>();
   @Setting("end-floor")
   private BlockPartyFloorPattern endFloor;
   @Setting("top-lobby")
   private Location topLobby;
   @Setting("top-first")
   private Location topFirst;
   @Setting("top-second")
   private Location topSecond;
   @Setting("top-third")
   private Location topThird;

   @Override
   public String getMode() {
      return "BlockParty";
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

   public Cuboid getFloorZone() {
      return this.floorZone;
   }

   public void setFloorZone(Cuboid floorZone2) {
      this.floorZone = floorZone2;
   }

   public List<BlockPartyFloorPattern> getFloors() {
      return this.floors;
   }

   public BlockPartyFloorPattern getEndFloor() {
      return this.endFloor;
   }

   public void setEndFloor(BlockPartyFloorPattern endFloor2) {
      this.endFloor = endFloor2;
   }

   public Location getTopLobby() {
      return this.topLobby;
   }

   public void setTopLobby(Location topLobby2) {
      this.topLobby = topLobby2;
   }

   public Location getTopFirst() {
      return this.topFirst;
   }

   public void setTopFirst(Location topFirst2) {
      this.topFirst = topFirst2;
   }

   public Location getTopSecond() {
      return this.topSecond;
   }

   public void setTopSecond(Location topSecond2) {
      this.topSecond = topSecond2;
   }

   public Location getTopThird() {
      return this.topThird;
   }

   public void setTopThird(Location topThird2) {
      this.topThird = topThird2;
   }
}
