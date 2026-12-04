package ro.fr33styler.arcade.game.blockparty.floor.color;

import ro.fr33styler.arcade.game.blockparty.config.message.BlockPartyMessages;

import com.google.common.math.IntMath;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.bukkit.Color;

public enum BlockPartyDyeColor {
   WHITE(0, Color.WHITE, BlockPartyMessages::ba, BlockPartyMessages::aK),
   ORANGE(1, Color.ORANGE, BlockPartyMessages::aW, BlockPartyMessages::aG),
   MAGENTA(2, Color.fromRGB(16722175), BlockPartyMessages::aV, BlockPartyMessages::aF),
   LIGHT_BLUE(3, Color.AQUA, BlockPartyMessages::aS, BlockPartyMessages::aC),
   YELLOW(4, Color.YELLOW, BlockPartyMessages::bb, BlockPartyMessages::aL),
   LIME(5, Color.fromRGB(8257300), BlockPartyMessages::aU, BlockPartyMessages::aE),
   PINK(6, Color.fromRGB(16722090), BlockPartyMessages::aX, BlockPartyMessages::aH),
   GRAY(7, Color.fromRGB(8421504), BlockPartyMessages::aQ, BlockPartyMessages::aA),
   LIGHT_GRAY(8, Color.fromRGB(11184810), BlockPartyMessages::aT, BlockPartyMessages::aD),
   CYAN(9, Color.TEAL, BlockPartyMessages::aP, BlockPartyMessages::az),
   PURPLE(10, Color.fromRGB(11151530), BlockPartyMessages::aY, BlockPartyMessages::aI),
   BLUE(11, Color.BLUE, BlockPartyMessages::aN, BlockPartyMessages::ax),
   BROWN(12, Color.fromRGB(9200640), BlockPartyMessages::aO, BlockPartyMessages::ay),
   GREEN(13, Color.fromRGB(2686760), BlockPartyMessages::aR, BlockPartyMessages::aB),
   RED(14, Color.RED, BlockPartyMessages::aZ, BlockPartyMessages::aJ),
   BLACK(15, Color.BLACK, BlockPartyMessages::aM, BlockPartyMessages::aw);

   private final int r;
   private final Color s;
   private final Function<BlockPartyMessages, String> t;
   private final Function<BlockPartyMessages, String> u;
   public static final BlockPartyDyeColor[] q = values();
   private static final BlockPartyDyeColor[] v = new BlockPartyDyeColor[]{ORANGE, MAGENTA, LIGHT_BLUE, YELLOW, LIME, PINK, CYAN, PURPLE, BLUE, BROWN, GREEN, RED};
   private static final Map<Integer, BlockPartyDyeColor> w = new HashMap<>();
   private static final BlockPartyDyeColor[] x = new BlockPartyDyeColor[]{WHITE, ORANGE, MAGENTA, LIGHT_BLUE, YELLOW, LIME, PINK, GRAY, LIGHT_GRAY, CYAN, PURPLE, BLUE, BROWN, GREEN, RED, BLACK};

   BlockPartyDyeColor(int var3, Color var4, Function<BlockPartyMessages, String> var5, Function<BlockPartyMessages, String> var6) {
      this.r = var3;
      this.s = var4;
      this.t = var5;
      this.u = var6;
   }

   public int a() {
      return this.r;
   }

   public Color b() {
      return this.s;
   }

   public String a(BlockPartyMessages var1) {
      return this.t.apply(var1);
   }

   public String b(BlockPartyMessages var1) {
      return this.u.apply(var1);
   }

   public static BlockPartyDyeColor a(int var0) {
      return w.get(var0);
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

         for (BlockPartyDyeColor var7 : v) {
            Color var8 = var7.b();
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
         w.put(var3.a(), var3);
      }
   }
}
