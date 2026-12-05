package ro.fr33styler.arcade.engine.leaderboard.storage;

import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class LeaderboardStorage implements Configuration {
   private final ConfigManager configManager;
   private final File file;
   @Setting("leaderboards")
   private Map<String, GameLeaderboardSettings> leaderboards = new HashMap<>();

   public LeaderboardStorage(ConfigManager configManager2, File file2) {
      this.configManager = configManager2;
      this.file = new File(file2, "leaderboards.yml");
   }

   public Map<String, GameLeaderboardSettings> getLeaderboards() {
      return this.leaderboards;
   }

   public void load() {
      this.configManager.tryLoad(this, this.file);
   }

   public void save() {
      this.configManager.trySave(this, this.file);
   }
}
