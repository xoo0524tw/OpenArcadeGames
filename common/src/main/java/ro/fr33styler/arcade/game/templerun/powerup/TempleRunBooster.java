package ro.fr33styler.arcade.game.templerun.powerup;

import ro.fr33styler.arcade.platform.compat.ArcadeColor;

public enum TempleRunBooster {
   COIN_BOOSTER(ArcadeColor.RED);

   private final ArcadeColor color;

   TempleRunBooster(ArcadeColor color) {
      this.color = color;
   }

   public ArcadeColor getColor() {
      return this.color;
   }
}
