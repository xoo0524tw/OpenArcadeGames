package ro.fr33styler.arcade.engine.sign;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GameSignSettings implements Configuration {
   @Setting("block")
   private Block block;
   @Setting("id")
   private String id;

   public Block getBlock() {
      return this.block;
   }

   public void setBlock(Block block2) {
      this.block = block2;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id2) {
      this.id = id2;
   }
}
