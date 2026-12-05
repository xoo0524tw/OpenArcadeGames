package ro.fr33styler.arcade.engine.network.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class RemoteJoinSettings implements Configuration {
   @Setting("kick-player-on-leave")
   private boolean kickPlayerOnLeave;
   @Setting("server-type")
   @AllowedStrings({"Hub", "Server"})
   private String serverType = "Hub";
   @Setting("Hub")
   private RemoteAddress hub = new RemoteAddress();
   @Setting("Server")
   private GameServerSettings server = new GameServerSettings();

   public boolean isKickPlayerOnLeave() {
      return this.kickPlayerOnLeave;
   }

   public String getServerType() {
      return this.serverType;
   }

   public RemoteAddress getHub() {
      return this.hub;
   }

   public GameServerSettings getServer() {
      return this.server;
   }
}
