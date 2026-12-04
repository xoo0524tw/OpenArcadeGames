package ro.fr33styler.arcade.engine.session.request;

import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.player.User;

interface PlayerSessionResponse {
   Result response(Session var1, User var2);
}
