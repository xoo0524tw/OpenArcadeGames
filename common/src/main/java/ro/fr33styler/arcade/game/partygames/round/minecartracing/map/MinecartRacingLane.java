package ro.fr33styler.arcade.game.partygames.round.minecartracing.map;

import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class MinecartRacingLane implements Configuration {
   @Setting("color")
   private PartyGamesTeamColor color;
   @Setting("spawn")
   private Location spawn;
   @Setting("minecart")
   private Location minecart;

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

   public Location getMinecart() {
      return this.minecart;
   }

   public void setMinecart(Location minecart2) {
      this.minecart = minecart2;
   }
}
