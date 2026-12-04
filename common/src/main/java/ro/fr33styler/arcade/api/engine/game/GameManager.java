package ro.fr33styler.arcade.api.engine.game;

import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.gamer.GameStatistics;
import ro.fr33styler.arcade.api.engine.game.session.Sessions;

public interface GameManager {
   String getId();

   String getName();

   void start();

   void stop();

   Sessions getSessions();

   GameStatistics getData(UUID var1);
}
