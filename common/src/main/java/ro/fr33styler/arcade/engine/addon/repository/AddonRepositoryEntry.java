package ro.fr33styler.arcade.engine.addon.repository;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class AddonRepositoryEntry implements Configuration {
   @Setting("name")
   String name;
   @Setting("author")
   String author;
   @Setting("version")
   String version;

   public String getName() {
      return this.name;
   }

   public String getAuthor() {
      return this.author;
   }

   public String getVersion() {
      return this.version;
   }
}
