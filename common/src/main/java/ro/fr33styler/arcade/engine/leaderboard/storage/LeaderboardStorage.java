package ro.fr33styler.arcade.engine.leaderboard.storage;

import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class LeaderboardStorage implements Configuration {
   private final ConfigManager a;
   private final File b;
   @Setting("leaderboards")
   private Map<String, GameLeaderboardSettings> c = new HashMap<>();

   public LeaderboardStorage(ConfigManager var1, File var2) {
      this.a = var1;
      this.b = new File(var2, "leaderboards.yml");
   }

   public Map<String, GameLeaderboardSettings> a() {
      return this.c;
   }

   public void b() {
      this.a.tryLoad(this, this.b);
   }

   public void c() {
      this.a.trySave(this, this.b);
   }
}
