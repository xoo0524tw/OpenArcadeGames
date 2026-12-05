package ro.fr33styler.arcade.game.partygames.round.pigfishing.map;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PigFishingLane implements Configuration {
   @Setting("color")
   private PartyGamesTeamColor color;
   @Setting("spawn")
   private Location spawn;
   @Setting("hole-zone")
   private Cuboid holeZone;
   @Setting("safe-zone")
   private Cuboid safeZone;

   public PartyGamesTeamColor getColor() {
      return this.color;
   }

   public void setColor(PartyGamesTeamColor color2) {
      this.color = color2;
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Cuboid getHoleZone() {
      return this.holeZone;
   }

   public void setHoleZone(Cuboid holeZone2) {
      this.holeZone = holeZone2;
   }

   public Cuboid getSafeZone() {
      return this.safeZone;
   }

   public void setSafeZone(Cuboid safeZone2) {
      this.safeZone = safeZone2;
   }
}
