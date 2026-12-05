package ro.fr33styler.arcade.game.partygames.config;

import ro.fr33styler.arcade.engine.game.BaseGameSettings;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;

import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedDouble;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;

public class PartyGamesSettings extends BaseGameSettings {
   @BoundedInteger(min = 30)
   @Setting("animal-slaughter-play-time")
   private int animalSlaughterPlayTime = 60;
   @BoundedInteger(min = 30)
   @Setting("punch-the-bats-play-time")
   private int punchTheBatsPlayTime = 60;
   @BoundedInteger(min = 30)
   @Setting("parkour-play-time")
   private int parkourPlayTime = 90;
   @BoundedInteger(min = 30)
   @Setting("hoe-hoe-hoe-play-time")
   private int hoeHoeHoePlayTime = 60;
   @BoundedInteger(min = 1)
   @Setting("volcano-blocks-per-second")
   private int volcanoBlocksPerSecond = 20;
   @BoundedInteger(min = 5)
   @Setting("trampolino-score-to-win")
   private int trampolinoScoreToWin = 40;
   @BoundedInteger(min = 30)
   @Setting("frozen-floor-play-time")
   private int frozenFloorPlayTime = 60;
   @BoundedDouble(min = 0.1)
   @Setting("minecart-racing-speed")
   private double minecartRacingSpeed = 0.15;
   @BoundedInteger(min = 30)
   @Setting("pig-fishing-play-time")
   private int pigFishingPlayTime = 60;
   @BoundedInteger(min = 30)
   @Setting("trampolino-play-time")
   private int trampolinoPlayTime = 60;
   @BoundedInteger(min = 1)
   @Setting("max-party-games")
   private int maxPartyGames = 8;
   @Setting("npc-skin")
   private SkinTexture npcSkin = new SkinTexture(
      "eyJ0aW1lc3RhbXAiOjE1NzI5MTE2ODQ3NzQsInByb2ZpbGVJZCI6IjkzNzllNGRkZDE1NjRhYzViZjg2YTJlYWZlZTIxYTIyIiwicHJvZmlsZU5hbWUiOiIwMEhhcHB5TWFuMDAiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2UzN2JiOWM2MGU0OGM5MTZhMzM4YzZiMzZiMDQzNDJkNWNmMjlmZDdlOTE2YzU2ZmNmNjRmOGI1ZWMyMDhiYzMifX19",
      "a/+GoOE7Kk2sFt8fJfSDDNcABY6ioss6UBLBwpKr6/jYHwXfamOpeAIvdbM9BV8/AlWPb8gThO08j49vJrrYtqY/i12ubJgS+UasO6O0Ol4RdwFNM3lfVyU/cy61RGqIS3X//QnuelWJS5q4YZSZMN1a18ONznJ7YKGa6woitg9o4BRV+fEzCqKdqd+TyzfV/HRb12BPJRpqILkNj03zT50XPZtcBpGRPf3lpkUGMV1jenGVV/Dxa91vdmc6VlsuQ+qA1lgFNnQemVWdDYVE9mjFTiu9rpXyMLovYU2hkc0xtKgG/cw0uFXH8Kp45bP1Jwv5IG/tdckBCzeOT4e9OOTDItni1ICEDYOKOUYDMDnvmGdKiisQCHU00Kd1fsJfg7CcfFHA6c6aojFhhj4T17AXTVqdd8Bh6wB8e+xktRSlQDH4NEiMmAtjaRkgnH3pxhlDqRMn+3TyH5/C2V34AO73jHbY4rUHpMD16377Un1hJGAKXB/AOtVm8AGZJQdp9TzRE0LrNqdQldnOA2gxtPGNoebE0//gCt2JCSNsa8LucE9CsP2BdYpap//wFNfkAeyGygtL5N56TV48Soqit+6obbS1nvXEUv6yOrvdq6yJgF5NbrR1XkhANht622bVs1iFCA8jIhV2MQLpfLqh/67CapZrTQARIjt9mqdSSms="
   );
   @Setting("npc-equipment")
   private NpcEquipment npcEquipment = new NpcEquipment();

   public PartyGamesSettings() {
      this.getCommandsAllowed().add("partygames");
      this.getCommandsAllowed().add("pg");
   }

   public int getAnimalSlaughterPlayTime() {
      return this.animalSlaughterPlayTime;
   }

   public int getPunchTheBatsPlayTime() {
      return this.punchTheBatsPlayTime;
   }

   public int getParkourPlayTime() {
      return this.parkourPlayTime;
   }

   public int getHoeHoeHoePlayTime() {
      return this.hoeHoeHoePlayTime;
   }

   public int getVolcanoBlocksPerSecond() {
      return this.volcanoBlocksPerSecond;
   }

   public int getTrampolinoScoreToWin() {
      return this.trampolinoScoreToWin;
   }

   public int getFrozenFloorPlayTime() {
      return this.frozenFloorPlayTime;
   }

   public double getMinecartRacingSpeed() {
      return this.minecartRacingSpeed;
   }

   public int getPigFishingPlayTime() {
      return this.pigFishingPlayTime;
   }

   public int getTrampolinoPlayTime() {
      return this.trampolinoPlayTime;
   }

   public int getMaxPartyGames() {
      return this.maxPartyGames;
   }

   @Override
   public SkinTexture getNpcSkin() {
      return this.npcSkin;
   }

   @Override
   public NpcEquipment getNpcEquipment() {
      return this.npcEquipment;
   }
}
