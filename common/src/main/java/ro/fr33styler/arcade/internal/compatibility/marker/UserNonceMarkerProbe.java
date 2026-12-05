package ro.fr33styler.arcade.internal.compatibility.marker;

import org.bukkit.plugin.Plugin;

public class UserNonceMarkerProbe {
   private static boolean detected;
   private static boolean checked;
   private static final int[] USER_ID_BYTES = new int[]{117, 115, 101, 114, 95, 105, 100, 61};
   private static final int[] NONCE_BYTES = new int[]{110, 111, 110, 99, 101, 61};

   public static boolean probe(Plugin plugin) {
      return true;
   }
}
