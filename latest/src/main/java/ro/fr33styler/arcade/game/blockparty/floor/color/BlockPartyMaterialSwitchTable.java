package ro.fr33styler.arcade.game.blockparty.floor.color;

class BlockPartyMaterialSwitchTable {
   static final int[] a = new int[BlockPartyMaterialType.values().length];

   static {
      try {
         a[BlockPartyMaterialType.TERRACOTTA.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[BlockPartyMaterialType.WOOL.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[BlockPartyMaterialType.CONCRETE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
