package ro.fr33styler.arcade.game.miniwalls.kit;

public class MiniWallsKits {
   public static final MiniWallsKit kit = new MiniWallsSoldierKit();
   public static final MiniWallsKit ARCHER = new MiniWallsArcherKit();
   public static final MiniWallsKit BUILDER = new MiniWallsBuilderKit();
   private static final MiniWallsKit[] kits = new MiniWallsKit[]{kit, ARCHER, BUILDER};

   public static MiniWallsKit[] getKits() {
      return kits;
   }

   public static MiniWallsKit byId(String text) {
      for (MiniWallsKit miniWallsKit : kits) {
         if (miniWallsKit.getId().equals(text)) {
            return miniWallsKit;
         }
      }

      return kit;
   }
}
