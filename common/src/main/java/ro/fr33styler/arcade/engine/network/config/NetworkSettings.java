package ro.fr33styler.arcade.engine.network.config;

import ro.fr33styler.arcade.engine.network.autojoin.AutoJoinSettings;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class NetworkSettings implements Configuration {
   @Setting("enabled")
   private boolean a;
   @Setting("mode")
   @AllowedStrings({"AutoScale", "Remote"})
   private String b = "AutoScale";
   @Setting("AutoScale")
   private AutoJoinSettings c = new AutoJoinSettings();
   @Setting("Remote")
   private RemoteJoinSettings d = new RemoteJoinSettings();

   public boolean a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public AutoJoinSettings c() {
      return this.c;
   }

   public RemoteJoinSettings d() {
      return this.d;
   }
}
