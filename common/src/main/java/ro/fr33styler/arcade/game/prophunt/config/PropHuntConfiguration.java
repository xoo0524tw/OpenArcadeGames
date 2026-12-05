package ro.fr33styler.arcade.game.prophunt.config;

import ro.fr33styler.arcade.game.prophunt.config.reward.PropHuntRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class PropHuntConfiguration {
   private final PropHuntRewards rewards = new PropHuntRewards();
   private final PropHuntSettings settings = new PropHuntSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public PropHuntRewards getRewards() {
      return this.rewards;
   }

   public PropHuntSettings getSettings() {
      return this.settings;
   }
}
