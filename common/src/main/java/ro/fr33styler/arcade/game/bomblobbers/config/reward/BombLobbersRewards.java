package ro.fr33styler.arcade.game.bomblobbers.config.reward;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class BombLobbersRewards implements Configuration {
   @Setting("enabled")
   private boolean a;
   @Setting("winners")
   private List<String> b = new ArrayList<>(List.of("eco give %player% 10"));
   @Setting("losers")
   private List<String> c = new ArrayList<>(List.of("eco give %player% 1"));

   public boolean a() {
      return this.a;
   }

   public List<String> b() {
      return this.b;
   }

   public List<String> c() {
      return this.c;
   }
}
