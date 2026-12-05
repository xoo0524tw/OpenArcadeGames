package ro.fr33styler.arcade.engine.world.block;

import java.util.function.Consumer;
import org.bukkit.block.Block;

public class BlockFloodFill {
   public static void forEachInRadius(int index, Block block, Consumer<Block> consumer) {
      for (int index2 = -index; index2 <= index; index2++) {
         for (int index3 = -index; index3 <= index; index3++) {
            for (int index4 = -index; index4 <= index; index4++) {
               if (index2 * index2 + index3 * index3 + index4 * index4 < index * index) {
                  Block block2 = block.getRelative(index2, index3, index4);
                  if (!block2.isEmpty()) {
                     consumer.accept(block2);
                  }
               }
            }
         }
      }
   }
}
