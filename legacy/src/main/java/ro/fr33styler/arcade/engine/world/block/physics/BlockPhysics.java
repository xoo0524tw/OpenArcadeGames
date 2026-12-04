package ro.fr33styler.arcade.engine.world.block.physics;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

public class BlockPhysics {
   private static final BlockFace[] a = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};
   private static final Set<Material> b = new HashSet<>();
   private static final Set<Material> c = new HashSet<>();

   private static void a() {
      b.add(Material.ACACIA_DOOR);
      b.add(Material.WOOD_PLATE);
      b.add(Material.STONE_PLATE);
      b.add(Material.GOLD_PLATE);
      b.add(Material.IRON_PLATE);
      b.add(Material.CARPET);
      b.add(Material.SAPLING);
      b.add(Material.DEAD_BUSH);
      b.add(Material.SIGN);
      b.add(Material.SIGN_POST);
      b.add(Material.WALL_SIGN);
      b.add(Material.ACTIVATOR_RAIL);
      b.add(Material.MELON_STEM);
      b.add(Material.PUMPKIN_STEM);
      b.add(Material.BIRCH_DOOR);
      b.add(Material.BROWN_MUSHROOM);
      b.add(Material.CAKE);
      b.add(Material.REDSTONE_COMPARATOR_ON);
      b.add(Material.REDSTONE_COMPARATOR_OFF);
      b.add(Material.DARK_OAK_DOOR);
      b.add(Material.DETECTOR_RAIL);
      b.add(Material.FIRE);
      b.add(Material.GRASS);
      b.add(Material.IRON_DOOR);
      b.add(Material.JUNGLE_DOOR);
      b.add(Material.WATER_LILY);
      b.add(Material.WOOD_DOOR);
      b.add(Material.POWERED_RAIL);
      b.add(Material.RAILS);
      b.add(Material.REDSTONE_WIRE);
      b.add(Material.RED_MUSHROOM);
      b.add(Material.SNOW);
      b.add(Material.SPRUCE_DOOR);
      b.add(Material.LONG_GRASS);
      b.add(Material.TORCH);
      b.add(Material.SAND);
      b.add(Material.ANVIL);
      b.add(Material.GRAVEL);
      b.add(Material.WHEAT);
      b.add(Material.RED_ROSE);
      b.add(Material.BANNER);
   }

   private static void b() {
      c.add(Material.LADDER);
      c.add(Material.WOOD_BUTTON);
      c.add(Material.COCOA);
      c.add(Material.WALL_SIGN);
      c.add(Material.TRAP_DOOR);
      c.add(Material.STONE_BUTTON);
      c.add(Material.TORCH);
      c.add(Material.REDSTONE_TORCH_ON);
      c.add(Material.REDSTONE_TORCH_OFF);
      c.add(Material.LEVER);
      c.add(Material.TRIPWIRE);
   }

   private static void a(Block var0, Queue<Block> var1) {
      Block var2 = var0.getRelative(BlockFace.UP);
      if (b.contains(var2.getType())) {
         var1.add(var2);
      }
   }

   private static void b(Block var0, Queue<Block> var1) {
      for (BlockFace var5 : a) {
         Block var6 = var0.getRelative(var5);
         if (c.contains(var6.getType())) {
            var1.add(var6);
         }
      }
   }

   private static void a(Block var0, Deque<Block> var1, Queue<Block> var2) {
      if (!var1.contains(var0)) {
         var1.add(var0);
         a(var0, var2);
         b(var0, var2);
      }
   }

   public static void a(Block var0, Consumer<Block> var1) {
      ArrayDeque var2 = new ArrayDeque();
      ArrayDeque var3 = new ArrayDeque();
      var3.add(var0);

      while (!var3.isEmpty()) {
         a((Block)var3.poll(), var2, var3);
      }

      while (!var2.isEmpty()) {
         var1.accept((Block)var2.removeLast());
      }
   }

   static {
      a();
      b();
   }
}
