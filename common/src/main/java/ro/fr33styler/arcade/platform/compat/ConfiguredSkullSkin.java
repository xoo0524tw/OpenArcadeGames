package ro.fr33styler.arcade.platform.compat;

import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

public final class ConfiguredSkullSkin {
   private final String url;
   private final SkinTexture skinTexture;

   public ConfiguredSkullSkin(String url, SkinTexture skinTexture) {
      this.url = url;
      this.skinTexture = skinTexture;
   }

   public String getUrl() {
      return this.url;
   }

   public SkinTexture getSkinTexture() {
      return this.skinTexture;
   }
}
