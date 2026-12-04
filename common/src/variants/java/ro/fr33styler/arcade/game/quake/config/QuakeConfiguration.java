package ro.fr33styler.arcade.game.quake.config;

import ro.fr33styler.arcade.game.quake.config.reward.QuakeRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class QuakeConfiguration {
   private final QuakeRewards a = new QuakeRewards();
   private final QuakeSettings b = new QuakeSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public QuakeRewards a() {
      return this.a;
   }

   public QuakeSettings b() {
      return this.b;
   }
}
