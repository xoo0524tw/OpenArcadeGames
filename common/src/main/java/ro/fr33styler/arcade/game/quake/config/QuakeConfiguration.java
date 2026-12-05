package ro.fr33styler.arcade.game.quake.config;

import ro.fr33styler.arcade.game.quake.config.reward.QuakeRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class QuakeConfiguration {
   private final QuakeRewards rewards = new QuakeRewards();
   private final QuakeSettings settings = new QuakeSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public QuakeRewards getRewards() {
      return this.rewards;
   }

   public QuakeSettings getSettings() {
      return this.settings;
   }
}
