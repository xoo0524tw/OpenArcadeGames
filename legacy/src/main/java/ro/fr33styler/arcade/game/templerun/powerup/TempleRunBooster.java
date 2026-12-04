package ro.fr33styler.arcade.game.templerun.powerup;

import org.bukkit.Material;

public enum TempleRunBooster {
   COIN_BOOSTER(Material.WOOL, 14);

   private final Material b;
   private final int c;
   private static final TempleRunBooster[] d = new TempleRunBooster[]{COIN_BOOSTER};

   TempleRunBooster(Material var3, int var4) {
      this.b = var3;
      this.c = var4;
   }

   public Material a() {
      return this.b;
   }

   public int b() {
      return this.c;
   }
}
