package ro.fr33styler.arcade.api.engine.game;

import ro.fr33styler.arcade.api.engine.game.session.Searcher;

public interface GameManagerRegistry {
   Searcher newGameSearcher();

   GameManager a(String var1);
}
