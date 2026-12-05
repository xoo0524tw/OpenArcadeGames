package ro.fr33styler.arcade.engine.network.autojoin;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class AutoJoinSettings implements Configuration {
   @Setting("return-server")
   private String returnServer = "hub";
   @Setting("kick-player-on-leave")
   private boolean kickPlayerOnLeave;

   public String getReturnServer() {
      return this.returnServer;
   }

   public boolean isKickPlayerOnLeave() {
      return this.kickPlayerOnLeave;
   }
}
