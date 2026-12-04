package ro.fr33styler.arcade.engine.network.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class RemoteAddress implements Configuration {
   @Setting("host")
   private String a = "127.0.0.1";
   @Setting("port")
   private int b = 25590;

   public String a() {
      return this.a;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public int b() {
      return this.b;
   }

   public void a(int var1) {
      this.b = var1;
   }
}
