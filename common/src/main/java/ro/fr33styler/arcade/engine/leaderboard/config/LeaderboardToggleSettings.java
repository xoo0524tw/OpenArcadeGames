package ro.fr33styler.arcade.engine.leaderboard.config;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class LeaderboardToggleSettings implements Configuration {
   @Setting("location")
   private Location location;
   @Setting("leaderboard-ids")
   private Set<String> leaderboardIds = new HashSet<>();

   public Location getLocation() {
      return this.location;
   }

   public void setLocation(Location location2) {
      this.location = location2;
   }

   public Set<String> getLeaderboardIds() {
      return this.leaderboardIds;
   }
}
