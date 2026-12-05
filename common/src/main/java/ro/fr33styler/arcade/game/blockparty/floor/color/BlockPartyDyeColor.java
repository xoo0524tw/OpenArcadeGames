package ro.fr33styler.arcade.game.blockparty.floor.color;

import ro.fr33styler.arcade.game.blockparty.config.message.BlockPartyMessages;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import com.google.common.math.IntMath;
import java.util.function.Function;
import org.bukkit.Color;
import org.bukkit.block.Block;

public enum BlockPartyDyeColor {
   WHITE(Color.WHITE, BlockPartyMessages::getColorWhiteFormat, BlockPartyMessages::getColorWhite),
   ORANGE(Color.ORANGE, BlockPartyMessages::getColorOrangeFormat, BlockPartyMessages::getColorOrange),
   MAGENTA(Color.fromRGB(16722175), BlockPartyMessages::getColorMagentaFormat, BlockPartyMessages::getColorMagenta),
   LIGHT_BLUE(Color.AQUA, BlockPartyMessages::getColorLightBlueFormat, BlockPartyMessages::getColorLightBlue),
   YELLOW(Color.YELLOW, BlockPartyMessages::getColorYellowFormat, BlockPartyMessages::getColorYellow),
   LIME(Color.fromRGB(8257300), BlockPartyMessages::getColorLimeFormat, BlockPartyMessages::getColorLime),
   PINK(Color.fromRGB(16722090), BlockPartyMessages::getColorPinkFormat, BlockPartyMessages::getColorPink),
   GRAY(Color.fromRGB(8421504), BlockPartyMessages::getColorGrayFormat, BlockPartyMessages::getColorGray),
   LIGHT_GRAY(Color.fromRGB(11184810), BlockPartyMessages::getColorLightGrayFormat, BlockPartyMessages::getColorLightGray),
   CYAN(Color.TEAL, BlockPartyMessages::getColorCyanFormat, BlockPartyMessages::getColorCyan),
   PURPLE(Color.fromRGB(11151530), BlockPartyMessages::getColorPurpleFormat, BlockPartyMessages::getColorPurple),
   BLUE(Color.BLUE, BlockPartyMessages::getColorBlueFormat, BlockPartyMessages::getColorBlue),
   BROWN(Color.fromRGB(9200640), BlockPartyMessages::getColorBrownFormat, BlockPartyMessages::getColorBrown),
   GREEN(Color.fromRGB(2686760), BlockPartyMessages::getColorGreenFormat, BlockPartyMessages::getColorGreen),
   RED(Color.RED, BlockPartyMessages::getColorRedFormat, BlockPartyMessages::getColorRed),
   BLACK(Color.BLACK, BlockPartyMessages::getColorBlackFormat, BlockPartyMessages::getColorBlack);

   private final Color color;
   private final Function<BlockPartyMessages, String> colorFormatResolver;
   private final Function<BlockPartyMessages, String> displayNameResolver;
   public static final BlockPartyDyeColor[] VALUES = values();
   private static final BlockPartyDyeColor[] VIBRANT_COLORS = new BlockPartyDyeColor[]{ORANGE, MAGENTA, LIGHT_BLUE, YELLOW, LIME, PINK, CYAN, PURPLE, BLUE, BROWN, GREEN, RED};
   private static final BlockPartyDyeColor[] ENUM_VALUES = values();

   BlockPartyDyeColor(Color color2, Function<BlockPartyMessages, String> function, Function<BlockPartyMessages, String> function2) {
      this.color = color2;
      this.colorFormatResolver = function;
      this.displayNameResolver = function2;
   }

   public ArcadeColor toArcadeColor() {
      return ArcadeColor.values()[this.ordinal()];
   }

   public ColoredBlockType toColoredBlockType(BlockPartyMaterialType blockPartyMaterialType) {
      return switch (blockPartyMaterialType) {
         case TERRACOTTA -> ColoredBlockType.TERRACOTTA;
         case WOOL -> ColoredBlockType.WOOL;
         case CONCRETE -> ColoredBlockType.CONCRETE;
      };
   }

   public Color getColor() {
      return this.color;
   }

   public String getColorFormat(BlockPartyMessages blockPartyMessages) {
      return this.colorFormatResolver.apply(blockPartyMessages);
   }

   public String getDisplayName(BlockPartyMessages blockPartyMessages) {
      return this.displayNameResolver.apply(blockPartyMessages);
   }

   public static BlockPartyDyeColor fromBlock(Block block) {
      int index = VersionAdapters.get().readBlockPartyColorIndex(block);
      return index >= 0 && index < VALUES.length ? VALUES[index] : null;
   }

   public static BlockPartyDyeColor nearestToColor(Color color2) {
      if (Math.max(color2.getRed(), Math.max(color2.getGreen(), color2.getBlue())) - Math.min(color2.getRed(), Math.min(color2.getGreen(), color2.getBlue())) <= 30) {
         int index = (color2.getRed() + color2.getGreen() + color2.getBlue()) / 3;
         if (index >= 215) {
            return WHITE;
         } else if (index >= 128) {
            return LIGHT_GRAY;
         } else {
            return index >= 40 ? GRAY : BLACK;
         }
      } else {
         BlockPartyDyeColor blockPartyDyeColor = null;
         double doubleVal = Double.MAX_VALUE;

         for (BlockPartyDyeColor blockPartyDyeColor2 : VIBRANT_COLORS) {
            Color color3 = blockPartyDyeColor2.getColor();
            int index2 = IntMath.pow(color3.getRed() - color2.getRed(), 2);
            int index3 = IntMath.pow(color3.getGreen() - color2.getGreen(), 2);
            int index4 = IntMath.pow(color3.getBlue() - color2.getBlue(), 2);
            double doubleVal2 = Math.sqrt(index2 + index3 + index4);
            if (doubleVal2 < doubleVal) {
               doubleVal = doubleVal2;
               blockPartyDyeColor = blockPartyDyeColor2;
            }
         }

         return blockPartyDyeColor;
      }
   }
}
