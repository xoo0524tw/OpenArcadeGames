package ro.fr33styler.arcade.game.templerun.config;

import ro.fr33styler.arcade.game.templerun.config.reward.TempleRunRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class TempleRunConfiguration {
   private final TempleRunRewards rewards = new TempleRunRewards();
   private final TempleRunSettings settings = new TempleRunSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public TempleRunRewards getRewards() {
      return this.rewards;
   }

   public TempleRunSettings getSettings() {
      return this.settings;
   }
}
