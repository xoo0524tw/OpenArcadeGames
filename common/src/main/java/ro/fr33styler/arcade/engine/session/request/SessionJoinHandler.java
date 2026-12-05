package ro.fr33styler.arcade.engine.session.request;

import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.player.User;

interface SessionJoinHandler {
   void join(Session var1, User var2);
}
