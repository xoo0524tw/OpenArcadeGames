package ro.fr33styler.arcade.game.bomblobbers.config.reward;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class BombLobbersRewards implements Configuration {
   @Setting("enabled")
   private boolean enabled;
   @Setting("winners")
   private List<String> winners = new ArrayList<>(List.of("eco give %player% 10"));
   @Setting("losers")
   private List<String> losers = new ArrayList<>(List.of("eco give %player% 1"));

   public boolean isEnabled() {
      return this.enabled;
   }

   public List<String> getWinners() {
      return this.winners;
   }

   public List<String> getLosers() {
      return this.losers;
   }
}
