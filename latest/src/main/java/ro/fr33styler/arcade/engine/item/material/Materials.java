package ro.fr33styler.arcade.engine.item.material;

import org.bukkit.Material;

public final class Materials {
   public static boolean a(Material var0) {
      return switch (MaterialColorSwitchTable.a[var0.ordinal()]) {
         case 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16 -> true;
         default -> false;
      };
   }
}
