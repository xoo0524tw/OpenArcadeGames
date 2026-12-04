package ro.fr33styler.arcade.game.tntrun.config;

import ro.fr33styler.arcade.game.tntrun.config.reward.TNTRunRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class TNTRunConfiguration {
   private final TNTRunRewards a = new TNTRunRewards();
   private final TNTRunSettings b = new TNTRunSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public TNTRunRewards a() {
      return this.a;
   }

   public TNTRunSettings b() {
      return this.b;
   }
}
