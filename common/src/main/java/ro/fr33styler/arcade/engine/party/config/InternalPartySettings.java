package ro.fr33styler.arcade.engine.party.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class InternalPartySettings implements Configuration {
   @Setting("command")
   private String command = "party";
   @Setting("aliases")
   private String[] aliases = new String[]{"par"};
   @BoundedInteger(min = 60)
   @Setting("purge-offline-parties-in-seconds")
   private int purgeOfflinePartiesInSeconds = 3600;

   public String getCommand() {
      return this.command;
   }

   public String[] getAliases() {
      return this.aliases;
   }

   public int getPurgeOfflinePartiesInSeconds() {
      return this.purgeOfflinePartiesInSeconds;
   }
}
