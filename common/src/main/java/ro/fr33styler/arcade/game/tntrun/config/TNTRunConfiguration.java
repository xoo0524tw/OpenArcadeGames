package ro.fr33styler.arcade.game.tntrun.config;

import ro.fr33styler.arcade.game.tntrun.config.reward.TNTRunRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class TNTRunConfiguration {
   private final TNTRunRewards rewards = new TNTRunRewards();
   private final TNTRunSettings settings = new TNTRunSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public TNTRunRewards getRewards() {
      return this.rewards;
   }

   public TNTRunSettings getSettings() {
      return this.settings;
   }
}
