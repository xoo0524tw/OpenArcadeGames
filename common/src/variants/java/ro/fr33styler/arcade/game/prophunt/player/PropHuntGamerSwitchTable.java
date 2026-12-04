package ro.fr33styler.arcade.game.prophunt.player;

import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

class PropHuntGamerSwitchTable {
   static final int[] a = new int[PropHuntPropType.values().length];

   static {
      try {
         a[PropHuntPropType.TNT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[PropHuntPropType.BLOCK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[PropHuntPropType.TOOL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
