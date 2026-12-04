package ro.fr33styler.arcade.game.miniwalls.map;

import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

class MiniWallsStageSwitchTable {
   static final int[] a = new int[MiniWallsTeamColor.values().length];

   static {
      try {
         a[MiniWallsTeamColor.RED.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         a[MiniWallsTeamColor.BLUE.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[MiniWallsTeamColor.GREEN.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[MiniWallsTeamColor.YELLOW.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
