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
   private final int a;
   private final int b;
   private final BlockPartyDyeColor[] blockPartyDyeColors;
   private final BlockPartyDyeColor[][] blockPartyDyeColors3;

   public BlockPartyFloorPattern(int index, int index2, BlockPartyDyeColor[] blockPartyDyeColors2, BlockPartyDyeColor[][] blockPartyDyeColors32) {
      this.b = index;
      this.a = index2;
      this.blockPartyDyeColors = blockPartyDyeColors2;
      this.blockPartyDyeColors3 = blockPartyDyeColors32;
   }

   public int a() {
      return this.b;
   }

   public int b() {
      return this.a;
   }

   public BlockPartyDyeColor[][] getBlockPartyDyeColors3() {
      return this.blockPartyDyeColors3;
   }

   public BlockPartyDyeColor d() {
      return this.blockPartyDyeColors[Randoms.a().nextInt(this.blockPartyDyeColors.length)];
   }

   public void a(ServerPlatform serverPlatform, Cuboid cuboid, BlockPartyDyeColor[] blockPartyDyeColors2, BlockPartyMaterialType blockPartyMaterialType) {
      int index = cuboid.d();
      int index2 = cuboid.f();
      Block block = cuboid.b().getBlock();

      for (int index3 = 0; index3 < index; index3++) {
         for (int index4 = 0; index4 < index2; index4++) {
            Block block2 = block.getRelative(index3, 0, index4);
            BlockPartyDyeColor blockPartyDyeColor = blockPartyDyeColors2[this.blockPartyDyeColors3[index3][index4].ordinal()];
            VersionAdapters.get().setBlockPartyBlock(serverPlatform, block2, blockPartyMaterialType.ordinal(), blockPartyDyeColor.toArcadeColor());
         }
      }
   }

   public static BlockPartyFloorPattern a(Cuboid cuboid) {
      int index = cuboid.d();
      int index2 = cuboid.f();
      int index3 = 0;
      BlockPartyDyeColor[] blockPartyDyeColors2 = new BlockPartyDyeColor[16];
      Block block = cuboid.b().getBlock();
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[index][index2];

      for (int index4 = 0; index4 < index; index4++) {
         for (int index5 = 0; index5 < index2; index5++) {
            BlockPartyDyeColor blockPartyDyeColor = BlockPartyDyeColor.a(block.getRelative(index4, 0, index5));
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

   public static BlockPartyFloorPattern a(BufferedImage bufferedImage) {
      int index = bufferedImage.getWidth();
      int index2 = bufferedImage.getHeight();
      int index3 = 0;
      BlockPartyDyeColor[] blockPartyDyeColors2 = new BlockPartyDyeColor[16];
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[index][index2];

      for (int index4 = 0; index4 < index; index4++) {
         for (int index5 = 0; index5 < index2; index5++) {
            int index6 = bufferedImage.getRGB(index4, index5) & 16777215;
            BlockPartyDyeColor blockPartyDyeColor = BlockPartyDyeColor.a(Color.fromRGB(index6));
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

   public BlockPartyFloorPattern e() {
      BlockPartyDyeColor[] blockPartyDyeColors2 = new BlockPartyDyeColor[this.blockPartyDyeColors.length];
      System.arraycopy(this.blockPartyDyeColors, 0, blockPartyDyeColors2, 0, this.blockPartyDyeColors.length);
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[this.b][this.a];

      for (int index = 0; index < this.b; index++) {
         blockPartyDyeColorsArray[index] = new BlockPartyDyeColor[this.a];
         System.arraycopy(this.blockPartyDyeColors3[index], 0, blockPartyDyeColorsArray[index], 0, this.a);
      }

      return new BlockPartyFloorPattern(this.b, this.a, blockPartyDyeColors2, blockPartyDyeColorsArray);
   }
}
