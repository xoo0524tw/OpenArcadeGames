package ro.fr33styler.arcade.game.miniwalls.kit;

public class MiniWallsKits {
   public static final MiniWallsKit a = new MiniWallsSoldierKit();
   public static final MiniWallsKit b = new MiniWallsArcherKit();
   public static final MiniWallsKit c = new MiniWallsBuilderKit();
   private static final MiniWallsKit[] d = new MiniWallsKit[]{a, b, c};

   public static MiniWallsKit[] a() {
      return d;
   }

   public static MiniWallsKit a(String var0) {
      for (MiniWallsKit var4 : d) {
         if (var4.a().equals(var0)) {
            return var4;
         }
      }

      return a;
   }
}
