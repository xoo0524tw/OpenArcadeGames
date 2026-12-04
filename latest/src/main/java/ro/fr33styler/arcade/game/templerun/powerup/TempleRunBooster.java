package ro.fr33styler.arcade.game.templerun.powerup;

import org.bukkit.Material;

public enum TempleRunBooster {
   COIN_BOOSTER(Material.RED_WOOL);

   private final Material b;
   private static final TempleRunBooster[] c = values();

   TempleRunBooster(Material var3) {
      this.b = var3;
   }

   public Material a() {
      return this.b;
   }
}
