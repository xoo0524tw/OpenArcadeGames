package ro.fr33styler.arcade.game.blockparty.floor;

import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyDyeColor;
import ro.fr33styler.arcade.game.blockparty.floor.color.BlockPartyMaterialType;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.support.random.Randoms;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import org.apache.commons.lang.ArrayUtils;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.block.Block;

public class BlockPartyFloorPattern {
   private final int a;
   private final int b;
   private final BlockPartyDyeColor[] c;
   private final BlockPartyDyeColor[][] d;

   public BlockPartyFloorPattern(int var1, int var2, BlockPartyDyeColor[] var3, BlockPartyDyeColor[][] var4) {
      this.b = var1;
      this.a = var2;
      this.c = var3;
      this.d = var4;
   }

   public int a() {
      return this.b;
   }

   public int b() {
      return this.a;
   }

   public BlockPartyDyeColor[][] c() {
      return this.d;
   }

   public BlockPartyDyeColor d() {
      return this.c[Randoms.a().nextInt(this.c.length)];
   }

   public void a(ServerPlatform var1, Cuboid var2, BlockPartyDyeColor[] var3, BlockPartyMaterialType var4) {
      int var5 = var2.d();
      int var6 = var2.f();
      Block var7 = var2.b().getBlock();

      for (int var8 = 0; var8 < var5; var8++) {
         for (int var9 = 0; var9 < var6; var9++) {
            Block var10 = var7.getRelative(var8, 0, var9);
            BlockPartyDyeColor var11 = var3[this.d[var8][var9].ordinal()];
            var1.a(var10, var4.a(), var11.a());
         }
      }
   }

   public static BlockPartyFloorPattern a(Cuboid var0) {
      int var1 = var0.d();
      int var2 = var0.f();
      int var3 = 0;
      BlockPartyDyeColor[] var4 = new BlockPartyDyeColor[16];
      Block var5 = var0.b().getBlock();
      BlockPartyDyeColor[][] var6 = new BlockPartyDyeColor[var1][var2];

      for (int var7 = 0; var7 < var1; var7++) {
         for (int var8 = 0; var8 < var2; var8++) {
            Block var9 = var5.getRelative(var7, 0, var8);
            if (var9.getType() != Material.WOOL && var9.getType() != Material.STAINED_CLAY) {
               return null;
            }

            BlockPartyDyeColor var10 = BlockPartyDyeColor.a(var9.getData());
            if (var10 == null) {
               return null;
            }

            var6[var7][var8] = var10;
            if (!ArrayUtils.contains(var4, var10)) {
               var4[var3++] = var10;
            }
         }
      }

      return new BlockPartyFloorPattern(var1, var2, Arrays.copyOf(var4, var3), var6);
   }

   public static BlockPartyFloorPattern a(BufferedImage var0) {
      int var1 = var0.getWidth();
      int var2 = var0.getHeight();
      int var3 = 0;
      BlockPartyDyeColor[] var4 = new BlockPartyDyeColor[16];
      BlockPartyDyeColor[][] var5 = new BlockPartyDyeColor[var1][var2];

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var2; var7++) {
            int var8 = var0.getRGB(var6, var7) & 16777215;
            BlockPartyDyeColor var9 = BlockPartyDyeColor.a(Color.fromRGB(var8));
            if (var9 == null) {
               return null;
            }

            var5[var6][var7] = var9;
            if (!ArrayUtils.contains(var4, var9)) {
               var4[var3++] = var9;
            }
         }
      }

      return new BlockPartyFloorPattern(var1, var2, Arrays.copyOf(var4, var3), var5);
   }

   public BlockPartyFloorPattern e() {
      BlockPartyDyeColor[] var1 = new BlockPartyDyeColor[this.c.length];
      System.arraycopy(this.c, 0, var1, 0, this.c.length);
      BlockPartyDyeColor[][] var2 = new BlockPartyDyeColor[this.b][this.a];

      for (int var3 = 0; var3 < this.b; var3++) {
         var2[var3] = new BlockPartyDyeColor[this.a];
         System.arraycopy(this.d[var3], 0, var2[var3], 0, this.a);
      }

      return new BlockPartyFloorPattern(this.b, this.a, var1, var2);
   }
}
