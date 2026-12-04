package ro.fr33styler.arcade.game.prophunt.config;

import ro.fr33styler.arcade.game.prophunt.config.reward.PropHuntRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class PropHuntConfiguration {
   private final PropHuntRewards a = new PropHuntRewards();
   private final PropHuntSettings b = new PropHuntSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public PropHuntRewards a() {
      return this.a;
   }

   public PropHuntSettings b() {
      return this.b;
   }
}
