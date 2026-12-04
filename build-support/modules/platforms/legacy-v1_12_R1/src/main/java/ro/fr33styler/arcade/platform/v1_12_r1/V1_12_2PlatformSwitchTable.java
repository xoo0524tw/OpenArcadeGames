package ro.fr33styler.arcade.platform.v1_12_r1;

import org.bukkit.Material;

class V1_12_2PlatformSwitchTable {
   static final int[] a = new int[Material.values().length];

   static {
      try {
         a[Material.COBBLE_WALL.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         a[Material.FENCE.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         a[Material.SPRUCE_FENCE.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      try {
         a[Material.JUNGLE_FENCE.ordinal()] = 4;
      } catch (NoSuchFieldError var5) {
      }

      try {
         a[Material.BIRCH_FENCE.ordinal()] = 5;
      } catch (NoSuchFieldError var4) {
      }

      try {
         a[Material.ACACIA_FENCE.ordinal()] = 6;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[Material.STEP.ordinal()] = 7;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[Material.WOOD_STEP.ordinal()] = 8;
      } catch (NoSuchFieldError var1) {
      }
   }
}
