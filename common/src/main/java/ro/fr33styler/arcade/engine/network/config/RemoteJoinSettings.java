package ro.fr33styler.arcade.engine.network.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class RemoteJoinSettings implements Configuration {
   @Setting("kick-player-on-leave")
   private boolean a;
   @Setting("server-type")
   @AllowedStrings({"Hub", "Server"})
   private String b = "Hub";
   @Setting("Hub")
   private RemoteAddress c = new RemoteAddress();
   @Setting("Server")
   private GameServerSettings d = new GameServerSettings();

   public boolean a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public RemoteAddress c() {
      return this.c;
   }

   public GameServerSettings d() {
      return this.d;
   }
}
