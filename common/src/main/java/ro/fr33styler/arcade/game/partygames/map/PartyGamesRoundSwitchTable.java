package ro.fr33styler.arcade.game.partygames.map;

import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

class PartyGamesRoundSwitchTable {
   static final int[] ROUND_ORDINAL_MAP = new int[PartyRoundType.values().length];

   static {
      try {
         ROUND_ORDINAL_MAP[PartyRoundType.ANIMAL_SLAUGHTER.ordinal()] = 1;
      } catch (NoSuchFieldError var11) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.AVALANCHE.ordinal()] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.FROZEN_FLOOR.ordinal()] = 3;
      } catch (NoSuchFieldError var9) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.HOEHOEHOE.ordinal()] = 4;
      } catch (NoSuchFieldError var8) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.MINECART_RACING.ordinal()] = 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.JUNGLE_JUMP.ordinal()] = 6;
      } catch (NoSuchFieldError var6) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.THE_FLOOR_IS_LAVA.ordinal()] = 7;
      } catch (NoSuchFieldError var5) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.PIG_FISHING.ordinal()] = 8;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.PUNCH_THE_BATS.ordinal()] = 9;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.TRAMPOLINO.ordinal()] = 10;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ROUND_ORDINAL_MAP[PartyRoundType.VOLCANO.ordinal()] = 11;
      } catch (NoSuchFieldError var1) {
      }
   }
}
