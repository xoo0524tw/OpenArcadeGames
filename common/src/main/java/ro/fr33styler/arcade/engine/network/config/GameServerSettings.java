package ro.fr33styler.arcade.engine.network.config;

import java.util.LinkedHashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GameServerSettings implements Configuration {
   @Setting("server-name")
   private String serverName = "minigame1";
   @Setting("return-server")
   private String returnServer = "hub";
   @Setting("hub-servers")
   private Map<String, RemoteAddress> hubServers = new LinkedHashMap<>(Map.of("hub", new RemoteAddress()));

   public String getServerName() {
      return this.serverName;
   }

   public String getReturnServer() {
      return this.returnServer;
   }

   public Map<String, RemoteAddress> getHubServers() {
      return this.hubServers;
   }
}
