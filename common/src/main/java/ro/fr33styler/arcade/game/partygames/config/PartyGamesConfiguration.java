package ro.fr33styler.arcade.game.partygames.config;

import ro.fr33styler.arcade.game.partygames.config.reward.PartyGamesRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class PartyGamesConfiguration {
   private final PartyGamesRewards rewards = new PartyGamesRewards();
   private final PartyGamesSettings settings = new PartyGamesSettings();

   public void load(ConfigManager configManager, File file) {
      configManager.tryLoad(this.rewards, new File(file, "reward.yml"));
      configManager.tryLoad(this.settings, new File(file, "settings.yml"));
   }

   public PartyGamesRewards getRewards() {
      return this.rewards;
   }

   public PartyGamesSettings getSettings() {
      return this.settings;
   }
}
