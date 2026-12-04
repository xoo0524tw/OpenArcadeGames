package ro.fr33styler.arcade.game.bomblobbers.config;

import ro.fr33styler.arcade.game.bomblobbers.config.reward.BombLobbersRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class BombLobbersConfiguration {
   private final BombLobbersRewards a = new BombLobbersRewards();
   private final BombLobbersSettings b = new BombLobbersSettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public BombLobbersRewards a() {
      return this.a;
   }

   public BombLobbersSettings b() {
      return this.b;
   }
}
