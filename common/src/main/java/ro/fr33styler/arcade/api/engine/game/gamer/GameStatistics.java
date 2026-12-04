package ro.fr33styler.arcade.api.engine.game.gamer;

import java.util.UUID;

public interface GameStatistics {
   UUID getUUID();

   String getName();

   int getWins();

   int getWinStreak();

   int getCurrentWinStreak();

   int getLoses();
}
