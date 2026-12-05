package ro.fr33styler.arcade.game.splegg.config;

import ro.fr33styler.arcade.game.splegg.config.reward.SpleggRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class SpleggConfiguration {
   private final SpleggRewards rewards = new SpleggRewards();
   private final SpleggSettings settings = new SpleggSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public SpleggRewards getRewards() {
      return this.rewards;
   }

   public SpleggSettings getSettings() {
      return this.settings;
   }
}
