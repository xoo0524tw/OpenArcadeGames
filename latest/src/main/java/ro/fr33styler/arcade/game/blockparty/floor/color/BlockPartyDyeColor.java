package ro.fr33styler.arcade.game.blockparty.floor.color;

import ro.fr33styler.arcade.game.blockparty.config.message.BlockPartyMessages;

import com.google.common.math.IntMath;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Function;
import org.bukkit.Color;
import org.bukkit.Material;

public enum BlockPartyDyeColor {
   WHITE(Material.WHITE_TERRACOTTA, Material.WHITE_WOOL, Material.WHITE_CONCRETE, Color.WHITE, BlockPartyMessages::ba, BlockPartyMessages::aK),
   ORANGE(Material.ORANGE_TERRACOTTA, Material.ORANGE_WOOL, Material.ORANGE_CONCRETE, Color.ORANGE, BlockPartyMessages::aW, BlockPartyMessages::aG),
   MAGENTA(Material.MAGENTA_TERRACOTTA, Material.MAGENTA_WOOL, Material.MAGENTA_CONCRETE, Color.fromRGB(16722175), BlockPartyMessages::aV, BlockPartyMessages::aF),
   LIGHT_BLUE(Material.LIGHT_BLUE_TERRACOTTA, Material.LIGHT_BLUE_WOOL, Material.LIGHT_BLUE_CONCRETE, Color.AQUA, BlockPartyMessages::aS, BlockPartyMessages::aC),
   YELLOW(Material.YELLOW_TERRACOTTA, Material.YELLOW_WOOL, Material.YELLOW_CONCRETE, Color.YELLOW, BlockPartyMessages::bb, BlockPartyMessages::aL),
   LIME(Material.LIME_TERRACOTTA, Material.LIME_WOOL, Material.LIME_CONCRETE, Color.fromRGB(8257300), BlockPartyMessages::aU, BlockPartyMessages::aE),
   PINK(Material.PINK_TERRACOTTA, Material.PINK_WOOL, Material.PINK_CONCRETE, Color.fromRGB(16722090), BlockPartyMessages::aX, BlockPartyMessages::aH),
   GRAY(Material.GRAY_TERRACOTTA, Material.GRAY_WOOL, Material.GRAY_CONCRETE, Color.fromRGB(8421504), BlockPartyMessages::aQ, BlockPartyMessages::aA),
   LIGHT_GRAY(
      Material.LIGHT_GRAY_TERRACOTTA,
      Material.LIGHT_GRAY_WOOL,
      Material.LIGHT_GRAY_CONCRETE,
      Color.fromRGB(11184810),
      BlockPartyMessages::aT,
      BlockPartyMessages::aD
   ),
   CYAN(Material.CYAN_TERRACOTTA, Material.CYAN_WOOL, Material.CYAN_CONCRETE, Color.TEAL, BlockPartyMessages::aP, BlockPartyMessages::az),
   PURPLE(Material.PURPLE_TERRACOTTA, Material.PURPLE_WOOL, Material.PURPLE_CONCRETE, Color.fromRGB(11151530), BlockPartyMessages::aY, BlockPartyMessages::aI),
   BLUE(Material.BLUE_TERRACOTTA, Material.BLUE_WOOL, Material.BLUE_CONCRETE, Color.BLUE, BlockPartyMessages::aN, BlockPartyMessages::ax),
   BROWN(Material.BROWN_TERRACOTTA, Material.BROWN_WOOL, Material.BROWN_CONCRETE, Color.fromRGB(9200640), BlockPartyMessages::aO, BlockPartyMessages::ay),
   GREEN(Material.GREEN_TERRACOTTA, Material.GREEN_WOOL, Material.GREEN_CONCRETE, Color.fromRGB(2686760), BlockPartyMessages::aR, BlockPartyMessages::aB),
   RED(Material.RED_TERRACOTTA, Material.RED_WOOL, Material.RED_CONCRETE, Color.RED, BlockPartyMessages::aZ, BlockPartyMessages::aJ),
   BLACK(Material.BLACK_TERRACOTTA, Material.BLACK_WOOL, Material.BLACK_CONCRETE, Color.BLACK, BlockPartyMessages::aM, BlockPartyMessages::aw);

   private final Material r;
   private final Material s;
   private final Material t;
   private final Color u;
   private final Function<BlockPartyMessages, String> v;
   private final Function<BlockPartyMessages, String> w;
   public static final BlockPartyDyeColor[] q = values();
   private static final BlockPartyDyeColor[] x = new BlockPartyDyeColor[]{ORANGE, MAGENTA, LIGHT_BLUE, YELLOW, LIME, PINK, CYAN, PURPLE, BLUE, BROWN, GREEN, RED};
   private static final Map<Material, BlockPartyDyeColor> y = new IdentityHashMap<>();
   private static final BlockPartyDyeColor[] z = values();

   BlockPartyDyeColor(
      Material var3, Material var4, Material var5, Color var6, Function<BlockPartyMessages, String> var7, Function<BlockPartyMessages, String> var8
   ) {
      this.r = var3;
      this.s = var4;
      this.t = var5;
      this.u = var6;
      this.v = var7;
      this.w = var8;
   }

   public Material a(BlockPartyMaterialType var1) {
      return switch (BlockPartyMaterialSwitchTable.a[var1.ordinal()]) {
         case 1 -> this.r;
         case 2 -> this.s;
         case 3 -> this.t;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   public Color a() {
      return this.u;
   }

   public String a(BlockPartyMessages var1) {
      return this.v.apply(var1);
   }

   public String b(BlockPartyMessages var1) {
      return this.w.apply(var1);
   }

   public static BlockPartyDyeColor a(Material var0) {
      return y.get(var0);
   }

   public static BlockPartyDyeColor a(Color var0) {
      if (Math.max(var0.getRed(), Math.max(var0.getGreen(), var0.getBlue())) - Math.min(var0.getRed(), Math.min(var0.getGreen(), var0.getBlue())) <= 30) {
         int var14 = (var0.getRed() + var0.getGreen() + var0.getBlue()) / 3;
         if (var14 >= 215) {
            return WHITE;
         } else if (var14 >= 128) {
            return LIGHT_GRAY;
         } else {
            return var14 >= 40 ? GRAY : BLACK;
         }
      } else {
         BlockPartyDyeColor var1 = null;
         double var2 = Double.MAX_VALUE;

         for (BlockPartyDyeColor var7 : x) {
            Color var8 = var7.a();
            int var9 = IntMath.pow(var8.getRed() - var0.getRed(), 2);
            int var10 = IntMath.pow(var8.getGreen() - var0.getGreen(), 2);
            int var11 = IntMath.pow(var8.getBlue() - var0.getBlue(), 2);
            double var12 = Math.sqrt(var9 + var10 + var11);
            if (var12 < var2) {
               var2 = var12;
               var1 = var7;
            }
         }

         return var1;
      }
   }

   static {
      for (BlockPartyDyeColor var3 : q) {
         y.put(var3.a(BlockPartyMaterialType.TERRACOTTA), var3);
         y.put(var3.a(BlockPartyMaterialType.WOOL), var3);
         y.put(var3.a(BlockPartyMaterialType.CONCRETE), var3);
      }
   }
}
