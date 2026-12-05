package ro.fr33styler.arcade.game.bomblobbers.config;

import ro.fr33styler.arcade.game.bomblobbers.config.reward.BombLobbersRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class BombLobbersConfiguration {
   private final BombLobbersRewards rewards = new BombLobbersRewards();
   private final BombLobbersSettings settings = new BombLobbersSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public BombLobbersRewards getRewards() {
      return this.rewards;
   }

   public BombLobbersSettings getSettings() {
      return this.settings;
   }
}
