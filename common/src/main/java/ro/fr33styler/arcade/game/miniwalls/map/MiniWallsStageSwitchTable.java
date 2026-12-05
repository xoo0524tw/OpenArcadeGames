package ro.fr33styler.arcade.game.miniwalls.map;

import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

class MiniWallsStageSwitchTable {
   static final int[] STAGE_ORDINAL_MAP = new int[MiniWallsTeamColor.values().length];

   static {
      try {
         STAGE_ORDINAL_MAP[MiniWallsTeamColor.RED.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         STAGE_ORDINAL_MAP[MiniWallsTeamColor.BLUE.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         STAGE_ORDINAL_MAP[MiniWallsTeamColor.GREEN.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         STAGE_ORDINAL_MAP[MiniWallsTeamColor.YELLOW.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
