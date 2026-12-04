package ro.fr33styler.arcade.game.blockparty.config;

import ro.fr33styler.arcade.game.blockparty.config.reward.BlockPartyRewards;

import java.io.File;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;

public class BlockPartyConfiguration {
   private final BlockPartyRewards a = new BlockPartyRewards();
   private final BlockPartySettings b = new BlockPartySettings();

   public void a(ConfigManager var1, File var2) {
      var1.tryLoad(this.a, new File(var2, "reward.yml"));
      var1.tryLoad(this.b, new File(var2, "settings.yml"));
   }

   public BlockPartyRewards a() {
      return this.a;
   }

   public BlockPartySettings b() {
      return this.b;
   }
}
