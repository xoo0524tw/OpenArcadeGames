package ro.fr33styler.arcade.game.partygames.config;

import ro.fr33styler.arcade.game.partygames.config.reward.PartyGamesRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class PartyGamesConfiguration {
   private final PartyGamesRewards a = new PartyGamesRewards();
   private final PartyGamesSettings b = new PartyGamesSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public PartyGamesRewards a() {
      return this.a;
   }

   public PartyGamesSettings b() {
      return this.b;
   }
}
