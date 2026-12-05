package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;

public interface CountdownPhase {
   void onJoin(BaseGamer var1);

   void onLeave(BaseGamer var1);
}
