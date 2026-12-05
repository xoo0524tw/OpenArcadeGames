package ro.fr33styler.arcade.engine.world.block.physics;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.function.Consumer;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BlockPhysics {
   private static final BlockFace[] a = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};

   private static void a(Block block, Queue<Block> queue) {
      Block block2 = block.getRelative(BlockFace.UP);
      if (VersionAdapters.get().isPhysicsDependentBlock(block2.getType())) {
         queue.add(block2);
      }
   }

   private static void b(Block block, Queue<Block> queue) {
      for (BlockFace blockFace : a) {
         Block block2 = block.getRelative(blockFace);
         if (VersionAdapters.get().isWallAttachedBlock(block2.getType())) {
            queue.add(block2);
         }
      }
   }

   private static void a(Block block, Deque<Block> deque, Queue<Block> queue) {
      if (!deque.contains(block)) {
         deque.add(block);
         a(block, queue);
         b(block, queue);
      }
   }

   public static void a(Block block, Consumer<Block> consumer) {
      ArrayDeque<Block> visited = new ArrayDeque<>();
      ArrayDeque<Block> pending = new ArrayDeque<>();
      pending.add(block);

      while (!pending.isEmpty()) {
         a(pending.poll(), visited, pending);
      }

      while (!visited.isEmpty()) {
         consumer.accept(visited.removeLast());
      }
   }
}
