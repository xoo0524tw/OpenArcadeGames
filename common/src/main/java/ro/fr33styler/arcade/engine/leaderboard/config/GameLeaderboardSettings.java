package ro.fr33styler.arcade.engine.leaderboard.config;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GameLeaderboardSettings implements Configuration {
   @Setting("id")
   private String id;
   @Setting("mode")
   private String mode;
   @Setting("column")
   private String column;
   @Setting("location")
   private Location location;

   public String getId() {
      return this.id;
   }

   public void setId(String id2) {
      this.id = id2;
   }

   public String getMode() {
      return this.mode;
   }

   public void setMode(String mode2) {
      this.mode = mode2;
   }

   public String getColumn() {
      return this.column;
   }

   public void setColumn(String column2) {
      this.column = column2;
   }

   public void setLocation(Location location2) {
      this.location = location2;
   }
}
