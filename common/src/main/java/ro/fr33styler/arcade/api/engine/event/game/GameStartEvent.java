package ro.fr33styler.arcade.api.engine.event.game;

import org.bukkit.event.HandlerList;
import ro.fr33styler.arcade.api.engine.event.GameEvent;
import ro.fr33styler.arcade.api.engine.game.Game;

public class GameStartEvent extends GameEvent {
   private static final HandlerList HANDLERS = new HandlerList();

   public GameStartEvent(Game var1) {
      super(var1);
   }

   @Override
   public HandlerList getHandlers() {
      return HANDLERS;
   }

   public static HandlerList getHandlerList() {
      return HANDLERS;
   }
}
