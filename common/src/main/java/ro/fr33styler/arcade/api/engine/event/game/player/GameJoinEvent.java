package ro.fr33styler.arcade.api.engine.event.game.player;

import org.bukkit.event.HandlerList;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;

public class GameJoinEvent extends PlayerGameEvent {
   private static final HandlerList HANDLERS = new HandlerList();

   public GameJoinEvent(Gamer var1) {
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
