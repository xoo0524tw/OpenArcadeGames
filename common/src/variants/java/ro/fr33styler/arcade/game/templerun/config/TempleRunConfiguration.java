package ro.fr33styler.arcade.game.templerun.config;

import ro.fr33styler.arcade.game.templerun.config.reward.TempleRunRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class TempleRunConfiguration {
   private final TempleRunRewards a = new TempleRunRewards();
   private final TempleRunSettings b = new TempleRunSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public TempleRunRewards a() {
      return this.a;
   }

   public TempleRunSettings b() {
      return this.b;
   }
}
