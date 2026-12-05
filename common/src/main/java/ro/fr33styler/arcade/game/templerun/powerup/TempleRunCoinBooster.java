package ro.fr33styler.arcade.game.templerun.powerup;

import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;

public class TempleRunCoinBooster implements TempleRunPowerup {
   private int remainingTicks;
   private final double maxTicks;

   public TempleRunCoinBooster(int index) {
      this.remainingTicks = index;
      this.maxTicks = index;
   }

   public String getDisplayName(TempleRunMessages templeRunMessages) {
      return templeRunMessages.getPowerUpCoinBooster();
   }

   public double getProgressRatio() {
      return this.remainingTicks / this.maxTicks;
   }

   public int getRemainingTicks() {
      return this.remainingTicks;
   }

   public void setRemainingTicks(int index) {
      this.remainingTicks = index;
   }
}
