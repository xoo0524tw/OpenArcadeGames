package ro.fr33styler.arcade.game.partygames.config.reward;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PartyGamesRewards implements Configuration {
   @Setting("enabled")
   private boolean a;
   @Setting("first")
   private List<String> b = new ArrayList<>(List.of("eco give %player% 10"));
   @Setting("second")
   private List<String> c = new ArrayList<>(List.of("eco give %player% 6"));
   @Setting("third")
   private List<String> d = new ArrayList<>(List.of("eco give %player% 3"));
   @Setting("participants")
   private List<String> e = new ArrayList<>(List.of("eco give %player% 1"));

   public boolean a() {
      return this.a;
   }

   public List<String> b() {
      return this.b;
   }

   public List<String> c() {
      return this.c;
   }

   public List<String> d() {
      return this.d;
   }
}
