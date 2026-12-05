package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.Location;

public class LeaderboardGroup {
   private final String id;
   private final Location location;
   private final DefaultEngine engine;
   private final Map<String, LeaderboardSource> map = new LinkedHashMap<>();

   public LeaderboardGroup(DefaultEngine engine2, String text, Location location2) {
      this.id = text;
      this.location = location2;
      this.engine = engine2;
   }

   public String getId() {
      return this.id;
   }

   public Location getLocation() {
      return this.location;
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   public Map<String, LeaderboardSource> getMap() {
      return this.map;
   }

   public void refresh() {
      this.map.values().forEach(LeaderboardSource::refreshCache);
   }
}
