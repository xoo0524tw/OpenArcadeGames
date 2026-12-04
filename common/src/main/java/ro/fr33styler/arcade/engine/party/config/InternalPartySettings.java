package ro.fr33styler.arcade.engine.party.config;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class InternalPartySettings implements Configuration {
   @Setting("command")
   private String a = "party";
   @Setting("aliases")
   private String[] b = new String[]{"par"};
   @BoundedInteger(min = 60)
   @Setting("purge-offline-parties-in-seconds")
   private int c = 3600;

   public String a() {
      return this.a;
   }

   public String[] b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }
}
