package ro.fr33styler.arcade.api.engine.game.session;

public interface Sessions extends Iterable<Session> {
   Session getSession(String var1);

   Searcher getGameSearcher();
}
