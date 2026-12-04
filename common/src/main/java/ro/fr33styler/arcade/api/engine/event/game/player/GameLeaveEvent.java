package ro.fr33styler.arcade.api.engine.event.game.player;

import org.bukkit.event.HandlerList;
import ro.fr33styler.arcade.api.engine.event.game.player.GameLeaveEvent.Outcome;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;

public class GameLeaveEvent extends PlayerGameEvent {
   private final Outcome outcome;
   private static final HandlerList HANDLERS = new HandlerList();

   public GameLeaveEvent(Gamer var1) {
      super(var1);
      if (var1.getWins() > 0) {
         this.outcome = Outcome.WON;
      } else if (var1.getLoses() > 0) {
         this.outcome = Outcome.LOST;
      } else {
         this.outcome = Outcome.NONE;
      }
   }

   public Outcome getOutcome() {
      return this.outcome;
   }

   @Override
   public HandlerList getHandlers() {
      return HANDLERS;
   }

   public static HandlerList getHandlerList() {
      return HANDLERS;
   }

   public enum Outcome {
      WON,
      LOST,
      NONE;
   }
}
