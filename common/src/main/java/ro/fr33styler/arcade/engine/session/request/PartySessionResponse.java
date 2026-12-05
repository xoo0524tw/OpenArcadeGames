package ro.fr33styler.arcade.engine.session.request;

import java.util.List;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;

interface PartySessionResponse {
   Result response(Session var1, UUID var2, List<UUID> var3);
}
