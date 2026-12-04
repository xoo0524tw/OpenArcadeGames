package ro.fr33styler.arcade.engine.addon.repository;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class AddonRepositoryEntry implements Configuration {
   @Setting("name")
   String a;
   @Setting("author")
   String b;
   @Setting("version")
   String c;

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public String c() {
      return this.c;
   }
}
