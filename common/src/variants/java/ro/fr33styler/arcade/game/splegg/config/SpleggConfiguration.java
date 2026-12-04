package ro.fr33styler.arcade.game.splegg.config;

import ro.fr33styler.arcade.game.splegg.config.reward.SpleggRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class SpleggConfiguration {
   private final SpleggRewards a = new SpleggRewards();
   private final SpleggSettings b = new SpleggSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public SpleggRewards a() {
      return this.a;
   }

   public SpleggSettings b() {
      return this.b;
   }
}
