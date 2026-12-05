package ro.fr33styler.arcade.game.blockparty.floor;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyDyeColor;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyMaterialType;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.support.random.Randoms;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import org.apache.commons.lang.ArrayUtils;
import org.bukkit.Color;
import org.bukkit.block.Block;

public class BlockPartyFloorPattern {
   private final int length;
   private final int width;
   private final BlockPartyDyeColor[] blockPartyDyeColors;
   private final BlockPartyDyeColor[][] patternGrid;

   public BlockPartyFloorPattern(int index, int index2, BlockPartyDyeColor[] blockPartyDyeColors2, BlockPartyDyeColor[][] blockPartyDyeColors32) {
      this.width = index;
      this.length = index2;
      this.blockPartyDyeColors = blockPartyDyeColors2;
      this.patternGrid = blockPartyDyeColors32;
   }

   public int getWidth() {
      return this.width;
   }

   public int getLength() {
      return this.length;
   }

   public BlockPartyDyeColor[][] getPatternGrid() {
      return this.patternGrid;
   }

   public BlockPartyDyeColor pickRandomColor() {
      return this.blockPartyDyeColors[Randoms.current().nextInt(this.blockPartyDyeColors.length)];
   }

   public void applyToFloor(ServerPlatform serverPlatform, Cuboid cuboid, BlockPartyDyeColor[] blockPartyDyeColors2, BlockPartyMaterialType blockPartyMaterialType) {
      int index = cuboid.getSizeX();
      int index2 = cuboid.getSizeZ();
      Block block = cuboid.getMin().getBlock();

      for (int index3 = 0; index3 < index; index3++) {
         for (int index4 = 0; index4 < index2; index4++) {
            Block block2 = block.getRelative(index3, 0, index4);
            BlockPartyDyeColor blockPartyDyeColor = blockPartyDyeColors2[this.patternGrid[index3][index4].ordinal()];
            VersionAdapters.get().setBlockPartyBlock(serverPlatform, block2, blockPartyMaterialType.ordinal(), blockPartyDyeColor.toArcadeColor());
         }
      }
   }

   public static BlockPartyFloorPattern fromCuboid(Cuboid cuboid) {
      int index = cuboid.getSizeX();
      int index2 = cuboid.getSizeZ();
      int index3 = 0;
      BlockPartyDyeColor[] blockPartyDyeColors2 = new BlockPartyDyeColor[16];
      Block block = cuboid.getMin().getBlock();
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[index][index2];

      for (int index4 = 0; index4 < index; index4++) {
         for (int index5 = 0; index5 < index2; index5++) {
            BlockPartyDyeColor blockPartyDyeColor = BlockPartyDyeColor.fromBlock(block.getRelative(index4, 0, index5));
            if (blockPartyDyeColor == null) {
               return null;
            }

            blockPartyDyeColorsArray[index4][index5] = blockPartyDyeColor;
            if (!ArrayUtils.contains(blockPartyDyeColors2, blockPartyDyeColor)) {
               blockPartyDyeColors2[index3++] = blockPartyDyeColor;
            }
         }
      }

      return new BlockPartyFloorPattern(index, index2, Arrays.copyOf(blockPartyDyeColors2, index3), blockPartyDyeColorsArray);
   }

   public static BlockPartyFloorPattern fromImage(BufferedImage bufferedImage) {
      int index = bufferedImage.getWidth();
      int index2 = bufferedImage.getHeight();
      int index3 = 0;
      BlockPartyDyeColor[] blockPartyDyeColors2 = new BlockPartyDyeColor[16];
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[index][index2];

      for (int index4 = 0; index4 < index; index4++) {
         for (int index5 = 0; index5 < index2; index5++) {
            int index6 = bufferedImage.getRGB(index4, index5) & 16777215;
            BlockPartyDyeColor blockPartyDyeColor = BlockPartyDyeColor.nearestToColor(Color.fromRGB(index6));
            if (blockPartyDyeColor == null) {
               return null;
            }

            blockPartyDyeColorsArray[index4][index5] = blockPartyDyeColor;
            if (!ArrayUtils.contains(blockPartyDyeColors2, blockPartyDyeColor)) {
               blockPartyDyeColors2[index3++] = blockPartyDyeColor;
            }
         }
      }

      return new BlockPartyFloorPattern(index, index2, Arrays.copyOf(blockPartyDyeColors2, index3), blockPartyDyeColorsArray);
   }

   public BlockPartyFloorPattern copy() {
      BlockPartyDyeColor[] blockPartyDyeColors2 = new BlockPartyDyeColor[this.blockPartyDyeColors.length];
      System.arraycopy(this.blockPartyDyeColors, 0, blockPartyDyeColors2, 0, this.blockPartyDyeColors.length);
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[this.width][this.length];

      for (int index = 0; index < this.width; index++) {
         blockPartyDyeColorsArray[index] = new BlockPartyDyeColor[this.length];
         System.arraycopy(this.patternGrid[index], 0, blockPartyDyeColorsArray[index], 0, this.length);
      }

      return new BlockPartyFloorPattern(this.width, this.length, blockPartyDyeColors2, blockPartyDyeColorsArray);
   }
}
