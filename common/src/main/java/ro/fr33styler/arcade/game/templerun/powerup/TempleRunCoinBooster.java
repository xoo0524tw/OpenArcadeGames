package ro.fr33styler.arcade.game.templerun.powerup;

import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;

public class TempleRunCoinBooster implements TempleRunPowerup {
   private int a;
   private final double b;

   public TempleRunCoinBooster(int index) {
      this.a = index;
      this.b = index;
   }

   public String a(TempleRunMessages templeRunMessages) {
      return templeRunMessages.getPowerUpCoinBooster();
   }

   public double a() {
      return this.a / this.b;
   }

   public int b() {
      return this.a;
   }

   public void a(int index) {
      this.a = index;
   }
}
