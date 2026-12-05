package ro.fr33styler.arcade.game.blockparty.config;

import ro.fr33styler.arcade.game.blockparty.config.reward.BlockPartyRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class BlockPartyConfiguration {
   private final BlockPartyRewards rewards = new BlockPartyRewards();
   private final BlockPartySettings settings = new BlockPartySettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public BlockPartyRewards getRewards() {
      return this.rewards;
   }

   public BlockPartySettings getSettings() {
      return this.settings;
   }
}
