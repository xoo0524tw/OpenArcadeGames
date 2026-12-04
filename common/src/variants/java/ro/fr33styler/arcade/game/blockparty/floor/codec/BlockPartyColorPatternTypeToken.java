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
   public Object serialize(TypeContext var1, Object var2) {
      BlockPartyFloorPattern var3 = (BlockPartyFloorPattern)var2;
      StringBuilder var4 = new StringBuilder();
      var4.append(var3.a());
      var4.append(',');
      var4.append(var3.b());
      var4.append(';');

      for (int var5 = 0; var5 < var3.a(); var5++) {
         if (var5 > 0) {
            var4.append('-');
         }

         for (int var6 = 0; var6 < var3.b(); var6++) {
            var4.append(var3.c()[var5][var6].ordinal());
            var4.append(',');
         }
      }

      return new String(Base64.getEncoder().encode(Compression.a(var4.toString())));
   }

   public Object deserialize(TypeContext var1, Object var2) {
      String[] var3 = Compression.a(Base64.getDecoder().decode(var2.toString())).split(";");
      String[] var4 = var3[0].split(",");
      int var5 = Integer.parseInt(var4[0]);
      int var6 = Integer.parseInt(var4[1]);
      int var7 = 0;
      BlockPartyDyeColor[] var8 = new BlockPartyDyeColor[16];
      BlockPartyDyeColor[][] var9 = new BlockPartyDyeColor[var5][var6];
      String[] var10 = var3[1].split("-");

      for (int var11 = 0; var11 < var5; var11++) {
         String[] var12 = var10[var11].split(",");

         for (int var13 = 0; var13 < var6; var13++) {
            BlockPartyDyeColor var14 = BlockPartyDyeColor.q[Integer.parseInt(var12[var13])];
            var9[var11][var13] = var14;
            if (!ArrayUtils.contains(var8, var14)) {
               var8[var7++] = var14;
            }
         }
      }

      return new BlockPartyFloorPattern(var5, var6, Arrays.copyOf(var8, var7), var9);
   }
}
