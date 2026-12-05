package ro.fr33styler.arcade.engine.world.block.physics;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.function.Consumer;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BlockPhysics {
   private static final BlockFace[] HORIZONTAL_FACES = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};

   private static void collectAbove(Block block, Queue<Block> queue) {
      Block block2 = block.getRelative(BlockFace.UP);
      if (VersionAdapters.get().isPhysicsDependentBlock(block2.getType())) {
         queue.add(block2);
      }
   }

   private static void collectWallAttached(Block block, Queue<Block> queue) {
      for (BlockFace blockFace : HORIZONTAL_FACES) {
         Block block2 = block.getRelative(blockFace);
         if (VersionAdapters.get().isWallAttachedBlock(block2.getType())) {
            queue.add(block2);
         }
      }
   }

   private static void collectDependent(Block block, Deque<Block> deque, Queue<Block> queue) {
      if (!deque.contains(block)) {
         deque.add(block);
         collectAbove(block, queue);
         collectWallAttached(block, queue);
      }
   }

   public static void forEachDependent(Block block, Consumer<Block> consumer) {
      ArrayDeque<Block> visited = new ArrayDeque<>();
      ArrayDeque<Block> pending = new ArrayDeque<>();
      pending.add(block);

      while (!pending.isEmpty()) {
         collectDependent(pending.poll(), visited, pending);
      }

      while (!visited.isEmpty()) {
         consumer.accept(visited.removeLast());
      }
   }
}
