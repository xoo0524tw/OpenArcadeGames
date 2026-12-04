package ro.fr33styler.arcade.engine.world.block;

import java.util.function.Consumer;
import org.bukkit.block.Block;

public class BlockFloodFill {
   public static void a(int var0, Block var1, Consumer<Block> var2) {
      for (int var3 = -var0; var3 <= var0; var3++) {
         for (int var4 = -var0; var4 <= var0; var4++) {
            for (int var5 = -var0; var5 <= var0; var5++) {
               if (var3 * var3 + var4 * var4 + var5 * var5 < var0 * var0) {
                  Block var6 = var1.getRelative(var3, var4, var5);
                  if (!var6.isEmpty()) {
                     var2.accept(var6);
                  }
               }
            }
         }
      }
   }
}
