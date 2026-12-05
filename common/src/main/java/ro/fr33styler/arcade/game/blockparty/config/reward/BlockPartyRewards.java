package ro.fr33styler.arcade.game.blockparty.config.reward;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class BlockPartyRewards implements Configuration {
   @Setting("enabled")
   private boolean enabled;
   @Setting("winner")
   private List<String> winner = new ArrayList<>(List.of("eco give %player% 10"));
   @Setting("losers")
   private List<String> losers = new ArrayList<>(List.of("eco give %player% 1"));

   public boolean isEnabled() {
      return this.enabled;
   }

   public List<String> getWinner() {
      return this.winner;
   }

   public List<String> getLosers() {
      return this.losers;
   }
}
