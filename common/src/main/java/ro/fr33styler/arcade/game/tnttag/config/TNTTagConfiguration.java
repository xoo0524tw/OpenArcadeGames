package ro.fr33styler.arcade.game.tnttag.config;

import ro.fr33styler.arcade.game.tnttag.config.reward.TNTTagRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class TNTTagConfiguration {
   private final TNTTagRewards rewards = new TNTTagRewards();
   private final TNTTagSettings settings = new TNTTagSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public TNTTagRewards getRewards() {
      return this.rewards;
   }

   public TNTTagSettings getSettings() {
      return this.settings;
   }
}
