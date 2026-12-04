package ro.fr33styler.arcade.game.miniwalls.phase;

import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;

public enum MiniWallsStage {
   WALLS_FALL,
   MID_GAME,
   DEATH_MATCH;

   private static final MiniWallsStage[] d = {WALLS_FALL, MID_GAME, DEATH_MATCH};

   public String a(MiniWallsMessages var1) {
      return switch (this) {
         case WALLS_FALL -> var1.ax();
         case MID_GAME -> var1.ay();
         case DEATH_MATCH -> var1.az();
      };
   }
}
