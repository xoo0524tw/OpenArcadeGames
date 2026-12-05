package ro.fr33styler.arcade.platform.compat;

import org.bukkit.inventory.meta.ItemMeta;

public final class VersionAdapters {
   private static VersionAdapter adapter;

   private VersionAdapters() {
   }

   public static void set(VersionAdapter versionAdapter) {
      adapter = versionAdapter;
   }

   public static VersionAdapter get() {
      if (adapter == null) {
         throw new IllegalStateException("VersionAdapter is not initialized");
      }
      return adapter;
   }

   public static boolean isInitialized() {
      return adapter != null;
   }

   public static void applyCustomModelData(ItemMeta meta, Integer modelData) {
      if (adapter != null && meta != null) {
         adapter.applyCustomModelData(meta, modelData);
      }
   }
}
