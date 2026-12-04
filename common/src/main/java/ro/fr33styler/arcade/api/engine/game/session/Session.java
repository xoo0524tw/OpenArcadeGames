package ro.fr33styler.arcade.api.engine.game.session;

import java.util.Collection;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.player.User;
import ro.fr33styler.arcade.api.engine.text.Context;

public interface Session extends Context {
   String getId();

   Status getStatus();

   Result canPlay(UUID var1, Collection<UUID> var2);

   Result canPlay(User var1);

   Result canPlayStarted(UUID var1, Collection<UUID> var2);

   Result canPlayStarted(User var1);

   void addPlayerStarted(User var1);

   void addPlayer(User var1);

   Result canSpectate(UUID var1);

   Result canSpectate(User var1);

   void addSpectator(User var1);

   Result canRejoin(UUID var1);

   Result canRejoin(User var1);

   void addRejoin(User var1);
}
