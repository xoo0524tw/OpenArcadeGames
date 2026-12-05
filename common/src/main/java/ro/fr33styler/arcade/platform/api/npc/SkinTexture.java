package ro.fr33styler.arcade.platform.api.npc;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public final class SkinTexture implements Configuration {
   @Setting("value")
   private String value;
   @Setting("signature")
   private String signature;

   public SkinTexture() {
      this("", "");
   }

   public SkinTexture(String value) {
      this(value, "");
   }

   public SkinTexture(String value, String signature) {
      this.value = value;
      this.signature = signature;
   }

   public String getValue() {
      return this.value;
   }

   public String getSignature() {
      return this.signature;
   }
}
