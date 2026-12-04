package ro.fr33styler.arcade.api.engine.game.session;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Predicate;

public interface Searcher {
   Session get(UUID var1, Collection<UUID> var2);

   Session get(Predicate<Session> var1);
}
