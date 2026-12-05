package ro.fr33styler.arcade.game.partygames.config.reward;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PartyGamesRewards implements Configuration {
   @Setting("enabled")
   private boolean enabled;
   @Setting("first")
   private List<String> first = new ArrayList<>(List.of("eco give %player% 10"));
   @Setting("second")
   private List<String> second = new ArrayList<>(List.of("eco give %player% 6"));
   @Setting("third")
   private List<String> third = new ArrayList<>(List.of("eco give %player% 3"));
   @Setting("participants")
   private List<String> participants = new ArrayList<>(List.of("eco give %player% 1"));

   public boolean isEnabled() {
      return this.enabled;
   }

   public List<String> getFirst() {
      return this.first;
   }

   public List<String> getSecond() {
      return this.second;
   }

   public List<String> getThird() {
      return this.third;
   }
}
