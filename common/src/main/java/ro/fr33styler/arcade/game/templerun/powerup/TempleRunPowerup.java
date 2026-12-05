package ro.fr33styler.arcade.game.templerun.powerup;

import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;

public interface TempleRunPowerup {
   String getDisplayName(TempleRunMessages var1);

   double getProgressRatio();

   int getRemainingTicks();

   void setRemainingTicks(int var1);
}
