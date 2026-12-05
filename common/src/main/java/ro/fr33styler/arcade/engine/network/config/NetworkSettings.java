package ro.fr33styler.arcade.engine.network.config;

import ro.fr33styler.arcade.engine.network.autojoin.AutoJoinSettings;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class NetworkSettings implements Configuration {
   @Setting("enabled")
   private boolean enabled;
   @Setting("mode")
   @AllowedStrings({"AutoScale", "Remote"})
   private String mode = "AutoScale";
   @Setting("AutoScale")
   private AutoJoinSettings autoscale = new AutoJoinSettings();
   @Setting("Remote")
   private RemoteJoinSettings remote = new RemoteJoinSettings();

   public boolean isEnabled() {
      return this.enabled;
   }

   public String getMode() {
      return this.mode;
   }

   public AutoJoinSettings getAutoscale() {
      return this.autoscale;
   }

   public RemoteJoinSettings getRemote() {
      return this.remote;
   }
}
