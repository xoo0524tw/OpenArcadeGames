package ro.fr33styler.arcade.internal.compatibility.marker;

import org.bukkit.plugin.Plugin;

public class LeakMarkerProbe {
   private static boolean detected;
   private static boolean checked;
   private static final int[] MARKER_BYTES = new int[]{76, 101, 97, 107};

   public static boolean probe(Plugin plugin) {
      return true;
   }
}
