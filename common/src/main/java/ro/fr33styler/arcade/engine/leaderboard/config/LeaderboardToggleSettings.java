package ro.fr33styler.arcade.engine.leaderboard.config;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class LeaderboardToggleSettings implements Configuration {
   @Setting("location")
   private Location a;
   @Setting("leaderboard-ids")
   private Set<String> b = new HashSet<>();

   public Location a() {
      return this.a;
   }

   public void a(Location var1) {
      this.a = var1;
   }

   public Set<String> b() {
      return this.b;
   }
}
