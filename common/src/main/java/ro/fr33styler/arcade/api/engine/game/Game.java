package ro.fr33styler.arcade.api.engine.game;

import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.game.gamer.GamerSet;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;

public interface Game {
   Map getMap();

   Phase getPhase();

   Lifecycle getPhaseLifecycle();

   GameManager getManager();

   GamerSet<? extends Gamer> getGamers();
}
