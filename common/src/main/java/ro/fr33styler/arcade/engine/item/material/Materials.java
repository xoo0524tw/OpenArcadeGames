package ro.fr33styler.arcade.engine.item.material;

import org.bukkit.Material;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public final class Materials {
   public static boolean isWool(Material material) {
      return VersionAdapters.get().isWoolMaterial(material);
   }
}

