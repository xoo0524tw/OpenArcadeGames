package ro.fr33styler.arcade.api.engine.game.phase;

import ro.fr33styler.arcade.api.engine.text.Context;

public interface Phase extends Context {
   void start();

   void stop();

   String getName();

   PhaseType getType();

   void onTick(long var1);
}
