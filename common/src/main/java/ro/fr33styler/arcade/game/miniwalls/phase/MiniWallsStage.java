package ro.fr33styler.arcade.game.miniwalls.phase;

import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;

public enum MiniWallsStage {
   WALLS_FALL,
   MID_GAME,
   DEATH_MATCH;

   private static final MiniWallsStage[] VALUES = {WALLS_FALL, MID_GAME, DEATH_MATCH};

   public String getDisplayName(MiniWallsMessages miniWallsMessages) {
      return switch (this) {
         case WALLS_FALL -> miniWallsMessages.getStageWallsFall();
         case MID_GAME -> miniWallsMessages.getStageMidgame();
         case DEATH_MATCH -> miniWallsMessages.getStageDeathmatch();
      };
   }
}
