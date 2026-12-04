package ro.fr33styler.arcade.game.tnttag.config;

import ro.fr33styler.arcade.game.tnttag.config.reward.TNTTagRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class TNTTagConfiguration {
   private final TNTTagRewards a = new TNTTagRewards();
   private final TNTTagSettings b = new TNTTagSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public TNTTagRewards a() {
      return this.a;
   }

   public TNTTagSettings b() {
      return this.b;
   }
}
