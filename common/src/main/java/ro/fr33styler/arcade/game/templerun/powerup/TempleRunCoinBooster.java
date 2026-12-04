package ro.fr33styler.arcade.game.templerun.powerup;

import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;

public class TempleRunCoinBooster implements TempleRunPowerup {
   private int a;
   private final double b;

   public TempleRunCoinBooster(int var1) {
      this.a = var1;
      this.b = var1;
   }

   public String a(TempleRunMessages var1) {
      return var1.al();
   }

   public double a() {
      return this.a / this.b;
   }

   public int b() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }
}
