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
      b.add(Material.ACACIA_PRESSURE_PLATE);
      b.add(Material.ACACIA_SAPLING);
      b.add(Material.ACACIA_SIGN);
      b.add(Material.ACTIVATOR_RAIL);
      b.add(Material.ALLIUM);
      b.add(Material.ATTACHED_MELON_STEM);
      b.add(Material.ATTACHED_PUMPKIN_STEM);
      b.add(Material.AZURE_BLUET);
      b.add(Material.BAMBOO_SAPLING);
      b.add(Material.BEETROOTS);
      b.add(Material.BELL);
      b.add(Material.BIRCH_DOOR);
      b.add(Material.BIRCH_PRESSURE_PLATE);
      b.add(Material.BIRCH_SAPLING);
      b.add(Material.BIRCH_SIGN);
      b.add(Material.BLACK_BANNER);
      b.add(Material.BLACK_CARPET);
      b.add(Material.BLUE_BANNER);
      b.add(Material.BLUE_CARPET);
      b.add(Material.BLUE_ORCHID);
      b.add(Material.BROWN_BANNER);
      b.add(Material.BROWN_CARPET);
      b.add(Material.BROWN_MUSHROOM);
      b.add(Material.CAKE);
      b.add(Material.CARROTS);
      b.add(Material.COMPARATOR);
      b.add(Material.CORNFLOWER);
      b.add(Material.CYAN_BANNER);
      b.add(Material.CYAN_CARPET);
      b.add(Material.DANDELION);
      b.add(Material.DARK_OAK_DOOR);
      b.add(Material.DARK_OAK_PRESSURE_PLATE);
      b.add(Material.DARK_OAK_SAPLING);
      b.add(Material.DARK_OAK_SIGN);
      b.add(Material.DEAD_BUSH);
      b.add(Material.DETECTOR_RAIL);
      b.add(Material.FERN);
      b.add(Material.FIRE);
      b.add(Material.GRASS);
      b.add(Material.GRAY_BANNER);
      b.add(Material.GRAY_CARPET);
      b.add(Material.GREEN_BANNER);
      b.add(Material.GREEN_CARPET);
      b.add(Material.HEAVY_WEIGHTED_PRESSURE_PLATE);
      b.add(Material.IRON_DOOR);
      b.add(Material.JUNGLE_DOOR);
      b.add(Material.JUNGLE_PRESSURE_PLATE);
      b.add(Material.JUNGLE_SAPLING);
      b.add(Material.JUNGLE_SIGN);
      b.add(Material.LANTERN);
      b.add(Material.LARGE_FERN);
      b.add(Material.LIGHT_BLUE_BANNER);
      b.add(Material.LIGHT_BLUE_CARPET);
      b.add(Material.LIGHT_GRAY_BANNER);
      b.add(Material.LIGHT_GRAY_CARPET);
      b.add(Material.LIGHT_WEIGHTED_PRESSURE_PLATE);
      b.add(Material.LILAC);
      b.add(Material.LILY_OF_THE_VALLEY);
      b.add(Material.LILY_PAD);
      b.add(Material.LIME_BANNER);
      b.add(Material.LIME_CARPET);
      b.add(Material.MAGENTA_BANNER);
      b.add(Material.MAGENTA_CARPET);
      b.add(Material.MELON_STEM);
      b.add(Material.NETHER_PORTAL);
      b.add(Material.NETHER_WART);
      b.add(Material.OAK_DOOR);
      b.add(Material.OAK_PRESSURE_PLATE);
      b.add(Material.OAK_SAPLING);
      b.add(Material.OAK_SIGN);
      b.add(Material.ORANGE_BANNER);
      b.add(Material.ORANGE_CARPET);
      b.add(Material.ORANGE_TULIP);
      b.add(Material.OXEYE_DAISY);
      b.add(Material.PEONY);
      b.add(Material.PINK_BANNER);
      b.add(Material.PINK_CARPET);
      b.add(Material.PINK_TULIP);
      b.add(Material.POPPY);
      b.add(Material.POTATOES);
      b.add(Material.POWERED_RAIL);
      b.add(Material.PUMPKIN_STEM);
      b.add(Material.PURPLE_BANNER);
      b.add(Material.PURPLE_CARPET);
      b.add(Material.RAIL);
      b.add(Material.REDSTONE_TORCH);
      b.add(Material.REDSTONE_WIRE);
      b.add(Material.RED_BANNER);
      b.add(Material.RED_CARPET);
      b.add(Material.RED_MUSHROOM);
      b.add(Material.RED_TULIP);
      b.add(Material.REPEATER);
      b.add(Material.ROSE_BUSH);
      b.add(Material.SNOW);
      b.add(Material.SPRUCE_DOOR);
      b.add(Material.SPRUCE_PRESSURE_PLATE);
      b.add(Material.SPRUCE_SAPLING);
      b.add(Material.SPRUCE_SIGN);
      b.add(Material.STONE_PRESSURE_PLATE);
      b.add(Material.SUNFLOWER);
      b.add(Material.SWEET_BERRY_BUSH);
      b.add(Material.TALL_GRASS);
      b.add(Material.TORCH);
      b.add(Material.SAND);
      b.add(Material.RED_SAND);
      b.add(Material.ANVIL);
      b.add(Material.GRAVEL);
      b.add(Material.WHEAT);
      b.add(Material.WHITE_BANNER);
      b.add(Material.WHITE_CARPET);
      b.add(Material.WHITE_TULIP);
      b.add(Material.WITHER_ROSE);
      b.add(Material.YELLOW_BANNER);
      b.add(Material.YELLOW_CARPET);
      b.add(Material.BLACK_CONCRETE_POWDER);
      b.add(Material.BLUE_CONCRETE_POWDER);
      b.add(Material.BROWN_CONCRETE_POWDER);
      b.add(Material.CYAN_CONCRETE_POWDER);
      b.add(Material.GRAY_CONCRETE_POWDER);
      b.add(Material.GREEN_CONCRETE_POWDER);
      b.add(Material.LIGHT_BLUE_CONCRETE_POWDER);
      b.add(Material.LIGHT_GRAY_CONCRETE_POWDER);
      b.add(Material.LIME_CONCRETE_POWDER);
      b.add(Material.MAGENTA_CONCRETE_POWDER);
      b.add(Material.ORANGE_CONCRETE_POWDER);
      b.add(Material.PINK_CONCRETE_POWDER);
      b.add(Material.PURPLE_CONCRETE_POWDER);
      b.add(Material.RED_CONCRETE_POWDER);
      b.add(Material.WHITE_CONCRETE_POWDER);
      b.add(Material.YELLOW_CONCRETE_POWDER);
      b.add(Material.CAMPFIRE);
   }

   private static void b() {
      c.add(Material.LADDER);
      c.add(Material.OAK_BUTTON);
      c.add(Material.SPRUCE_BUTTON);
      c.add(Material.ACACIA_BUTTON);
      c.add(Material.BIRCH_BUTTON);
      c.add(Material.JUNGLE_BUTTON);
      c.add(Material.DARK_OAK_BUTTON);
      c.add(Material.COCOA);
      c.add(Material.OAK_SIGN);
      c.add(Material.SPRUCE_SIGN);
      c.add(Material.ACACIA_SIGN);
      c.add(Material.BIRCH_SIGN);
      c.add(Material.JUNGLE_SIGN);
      c.add(Material.DARK_OAK_SIGN);
      c.add(Material.SPRUCE_TRAPDOOR);
      c.add(Material.ACACIA_TRAPDOOR);
      c.add(Material.BIRCH_TRAPDOOR);
      c.add(Material.JUNGLE_TRAPDOOR);
      c.add(Material.DARK_OAK_TRAPDOOR);
      c.add(Material.STONE_BUTTON);
      c.add(Material.TORCH);
      c.add(Material.REDSTONE_TORCH);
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
