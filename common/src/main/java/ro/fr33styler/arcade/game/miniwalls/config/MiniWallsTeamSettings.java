package ro.fr33styler.arcade.game.miniwalls.config;

import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class MiniWallsTeamSettings implements Configuration {
   @Setting("color")
   private MiniWallsTeamColor color;
   @Setting("spawn")
   private Location spawn;
   @Setting("wither-spawn")
   private Location witherSpawn;

   public MiniWallsTeamSettings() {
   }

   public MiniWallsTeamSettings(MiniWallsTeamColor color2) {
      this.color = color2;
   }

   public MiniWallsTeamColor getColor() {
      return this.color;
   }

   public Location getSpawn() {
      return this.spawn;
   }

   public void setSpawn(Location spawn2) {
      this.spawn = spawn2;
   }

   public Location getWitherSpawn() {
      return this.witherSpawn;
   }

   public void setWitherSpawn(Location witherSpawn2) {
      this.witherSpawn = witherSpawn2;
   }
}
