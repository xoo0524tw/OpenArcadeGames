package ro.fr33styler.arcade.game.blockparty.floor.codec;

import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyDyeColor;
import ro.fr33styler.arcade.support.compression.Compression;

import java.util.Arrays;
import java.util.Base64;
import org.apache.commons.lang.ArrayUtils;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class BlockPartyColorPatternTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      BlockPartyFloorPattern blockPartyFloorPattern = (BlockPartyFloorPattern)obj;
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(blockPartyFloorPattern.getWidth());
      stringBuilder.append(',');
      stringBuilder.append(blockPartyFloorPattern.getLength());
      stringBuilder.append(';');

      for (int index = 0; index < blockPartyFloorPattern.getWidth(); index++) {
         if (index > 0) {
            stringBuilder.append('-');
         }

         for (int index2 = 0; index2 < blockPartyFloorPattern.getLength(); index2++) {
            stringBuilder.append(blockPartyFloorPattern.getPatternGrid()[index][index2].ordinal());
            stringBuilder.append(',');
         }
      }

      return new String(Base64.getEncoder().encode(Compression.compressString(stringBuilder.toString())));
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      String[] texts = Compression.decompressString(Base64.getDecoder().decode(obj.toString())).split(";");
      String[] texts2 = texts[0].split(",");
      int index = Integer.parseInt(texts2[0]);
      int index2 = Integer.parseInt(texts2[1]);
      int index3 = 0;
      BlockPartyDyeColor[] blockPartyDyeColors = new BlockPartyDyeColor[16];
      BlockPartyDyeColor[][] blockPartyDyeColorsArray = new BlockPartyDyeColor[index][index2];
      String[] texts3 = texts[1].split("-");

      for (int index4 = 0; index4 < index; index4++) {
         String[] texts4 = texts3[index4].split(",");

         for (int index5 = 0; index5 < index2; index5++) {
            BlockPartyDyeColor blockPartyDyeColor = BlockPartyDyeColor.VALUES[Integer.parseInt(texts4[index5])];
            blockPartyDyeColorsArray[index4][index5] = blockPartyDyeColor;
            if (!ArrayUtils.contains(blockPartyDyeColors, blockPartyDyeColor)) {
               blockPartyDyeColors[index3++] = blockPartyDyeColor;
            }
         }
      }

      return new BlockPartyFloorPattern(index, index2, Arrays.copyOf(blockPartyDyeColors, index3), blockPartyDyeColorsArray);
   }
}
