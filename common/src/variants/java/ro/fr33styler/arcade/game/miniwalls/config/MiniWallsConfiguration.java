package ro.fr33styler.arcade.game.miniwalls.config;

import ro.fr33styler.arcade.game.miniwalls.config.reward.MiniWallsRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class MiniWallsConfiguration {
   private final MiniWallsRewards a = new MiniWallsRewards();
   private final MiniWallsSettings b = new MiniWallsSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public MiniWallsRewards a() {
      return this.a;
   }

   public MiniWallsSettings b() {
      return this.b;
   }
}
