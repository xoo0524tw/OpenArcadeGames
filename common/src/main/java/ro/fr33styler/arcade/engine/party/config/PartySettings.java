package ro.fr33styler.arcade.engine.party.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Comment;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class PartySettings implements Configuration {
   @Setting("mode")
   @AllowedStrings({"None", "Internal", "PartyAndFriends", "PartyAndFriendsSpigot", "Parties"})
   @Comment({"Available party modes are: ", "None, Internal, PartyAndFriends, PartyAndFriendsSpigot, Parties, Voxy"})
   private String mode = "Internal";
   @Setting("Internal")
   private InternalPartySettings internal = new InternalPartySettings();

   public String getMode() {
      return this.mode;
   }

   public InternalPartySettings getInternal() {
      return this.internal;
   }
}
