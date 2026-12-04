package ro.fr33styler.arcade.game.blockparty.floor.color;

import org.bukkit.Material;

public enum BlockPartyMaterialType {
   TERRACOTTA(Material.STAINED_CLAY),
   WOOL(Material.WOOL);

   private final Material c;
   private static final BlockPartyMaterialType[] d = new BlockPartyMaterialType[]{TERRACOTTA, WOOL};

   BlockPartyMaterialType(Material var3) {
      this.c = var3;
   }

   public Material a() {
      return this.c;
   }
}
