package ro.fr33styler.arcade.game.miniwalls.config;

import ro.fr33styler.arcade.game.miniwalls.config.reward.MiniWallsRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class MiniWallsConfiguration {
   private final MiniWallsRewards rewards = new MiniWallsRewards();
   private final MiniWallsSettings settings = new MiniWallsSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public MiniWallsRewards getRewards() {
      return this.rewards;
   }

   public MiniWallsSettings getSettings() {
      return this.settings;
   }
}
