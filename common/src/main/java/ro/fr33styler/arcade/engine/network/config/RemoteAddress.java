package ro.fr33styler.arcade.engine.network.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class RemoteAddress implements Configuration {
   @Setting("host")
   private String host = "127.0.0.1";
   @Setting("port")
   private int port = 25590;

   public String getHost() {
      return this.host;
   }

   public void setHost(String host2) {
      this.host = host2;
   }

   public int getPort() {
      return this.port;
   }

   public void setPort(int port2) {
      this.port = port2;
   }
}
