package ro.fr33styler.arcade.game.prophunt.player;

import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;

class PropHuntGamerSwitchTable {
   static final int[] PROP_TYPE_SWITCH_MAP = new int[PropHuntPropType.values().length];

   static {
      try {
         PROP_TYPE_SWITCH_MAP[PropHuntPropType.TNT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         PROP_TYPE_SWITCH_MAP[PropHuntPropType.BLOCK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         PROP_TYPE_SWITCH_MAP[PropHuntPropType.TOOL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
