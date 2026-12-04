package ro.fr33styler.arcade.platform.api.npc;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public final class SkinTexture implements Configuration {
   @Setting("value")
   private String a;
   @Setting("signature")
   private String b;

   public SkinTexture() {
      this("", "");
   }

   public SkinTexture(String var1) {
      this(var1, "");
   }

   public SkinTexture(String var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }
}
