package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.Location;

public class LeaderboardGroup {
   private final String a;
   private final Location b;
   private final DefaultEngine c;
   private final Map<String, LeaderboardSource> d = new LinkedHashMap<>();

   public LeaderboardGroup(DefaultEngine var1, String var2, Location var3) {
      this.a = var2;
      this.b = var3;
      this.c = var1;
   }

   public String a() {
      return this.a;
   }

   public Location b() {
      return this.b;
   }

   public DefaultEngine c() {
      return this.c;
   }

   public Map<String, LeaderboardSource> d() {
      return this.d;
   }

   public void e() {
      this.d.values().forEach(LeaderboardSource::d);
   }
}
