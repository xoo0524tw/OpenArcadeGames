package ro.fr33styler.arcade.api.engine.game.phase;

public interface Lifecycle {
   Phase getWaiting();

   Phase getPlaying();

   Phase getEnding();

   Phase getResetting();
}
