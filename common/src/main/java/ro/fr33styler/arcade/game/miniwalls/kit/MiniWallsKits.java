package ro.fr33styler.arcade.game.miniwalls.kit;

public class MiniWallsKits {
   public static final MiniWallsKit kit = new MiniWallsSoldierKit();
   public static final MiniWallsKit kit4 = new MiniWallsArcherKit();
   public static final MiniWallsKit kit2 = new MiniWallsBuilderKit();
   private static final MiniWallsKit[] kits = new MiniWallsKit[]{kit, kit4, kit2};

   public static MiniWallsKit[] getKits() {
      return kits;
   }

   public static MiniWallsKit a(String text) {
      for (MiniWallsKit miniWallsKit : kits) {
         if (miniWallsKit.a().equals(text)) {
            return miniWallsKit;
         }
      }

      return kit;
   }
}
