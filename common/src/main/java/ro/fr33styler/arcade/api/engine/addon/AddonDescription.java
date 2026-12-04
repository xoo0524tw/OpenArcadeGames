package ro.fr33styler.arcade.api.engine.addon;

import org.apache.commons.lang.Validate;
import ro.fr33styler.arcade.api.engine.addon.annotation.Description;

public class AddonDescription {
   private final String id;
   private final String author;
   private final String version;

   public AddonDescription(Addon var1) {
      Description var2 = var1.getClass().getAnnotation(Description.class);
      Validate.notNull(var2, "The addon must have a description annotation!");
      this.id = var2.id();
      this.author = var2.author();
      this.version = var2.version();
   }

   public String getId() {
      return this.id;
   }

   public String getAuthor() {
      return this.author;
   }

   public String getVersion() {
      return this.version;
   }
}
