package ro.fr33styler.arcade.engine.network.config;

import java.util.LinkedHashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class GameServerSettings implements Configuration {
   @Setting("server-name")
   private String a = "minigame1";
   @Setting("return-server")
   private String b = "hub";
   @Setting("hub-servers")
   private Map<String, RemoteAddress> c = new LinkedHashMap<>(Map.of("hub", new RemoteAddress()));

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public Map<String, RemoteAddress> c() {
      return this.c;
   }
}
