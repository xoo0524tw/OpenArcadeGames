package ro.fr33styler.arcade.internal.compatibility.marker;

import org.bukkit.plugin.Plugin;

public class VendorMarkerProbe {
   private static boolean detected;
   private static boolean checked;
   private static final int[] SPIGOT_BYTES = new int[]{115, 112, 105, 103, 111, 116, 109, 99, 46};
   private static final int[] VOXEL_BYTES = new int[]{118, 111, 120, 101, 108, 46, 115, 104, 111, 112};
   private static final int[] USER_ID_BYTES = new int[]{117, 115, 101, 114, 95, 105, 100, 61};
   private static final int[] NONCE_BYTES = new int[]{110, 111, 110, 99, 101, 61};

   public static boolean probe(Plugin plugin) {
      return true;
   }
}
