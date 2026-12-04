package ro.fr33styler.arcade.engine.network.autojoin;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class AutoJoinSettings implements Configuration {
   @Setting("return-server")
   private String a = "hub";
   @Setting("kick-player-on-leave")
   private boolean b;

   public String a() {
      return this.a;
   }

   public boolean b() {
      return this.b;
   }
}
