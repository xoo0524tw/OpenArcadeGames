package ro.fr33styler.arcade.engine.sign;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GameSignSettings implements Configuration {
   @Setting("block")
   private Block a;
   @Setting("id")
   private String b;

   public Block a() {
      return this.a;
   }

   public void a(Block var1) {
      this.a = var1;
   }

   public String b() {
      return this.b;
   }

   public void a(String var1) {
      this.b = var1;
   }
}
