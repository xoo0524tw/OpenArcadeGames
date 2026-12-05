package ro.fr33styler.arcade.game.partygames.map;

import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

class PartyGamesRoundSwitchTable {
   static final int[] a = new int[PartyRoundType.values().length];

   static {
      try {
         a[PartyRoundType.ANIMAL_SLAUGHTER.ordinal()] = 1;
      } catch (NoSuchFieldError var11) {
      }

      try {
         a[PartyRoundType.AVALANCHE.ordinal()] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         a[PartyRoundType.FROZEN_FLOOR.ordinal()] = 3;
      } catch (NoSuchFieldError var9) {
      }

      try {
         a[PartyRoundType.HOEHOEHOE.ordinal()] = 4;
      } catch (NoSuchFieldError var8) {
      }

      try {
         a[PartyRoundType.MINECART_RACING.ordinal()] = 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         a[PartyRoundType.JUNGLE_JUMP.ordinal()] = 6;
      } catch (NoSuchFieldError var6) {
      }

      try {
         a[PartyRoundType.THE_FLOOR_IS_LAVA.ordinal()] = 7;
      } catch (NoSuchFieldError var5) {
      }

      try {
         a[PartyRoundType.PIG_FISHING.ordinal()] = 8;
      } catch (NoSuchFieldError var4) {
      }

      try {
         a[PartyRoundType.PUNCH_THE_BATS.ordinal()] = 9;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[PartyRoundType.TRAMPOLINO.ordinal()] = 10;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[PartyRoundType.VOLCANO.ordinal()] = 11;
      } catch (NoSuchFieldError var1) {
      }
   }
}
