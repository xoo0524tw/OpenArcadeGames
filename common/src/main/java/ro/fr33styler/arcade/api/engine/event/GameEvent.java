package ro.fr33styler.arcade.api.engine.event;

import org.bukkit.event.Event;
import ro.fr33styler.arcade.api.engine.game.Game;

public abstract class GameEvent extends Event {
   private final Game game;

   public GameEvent(Game var1) {
      this.game = var1;
   }

   public Game getGame() {
      return this.game;
   }
}
