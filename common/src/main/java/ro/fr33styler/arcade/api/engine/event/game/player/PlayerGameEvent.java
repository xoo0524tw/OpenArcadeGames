package ro.fr33styler.arcade.api.engine.event.game.player;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.event.GameEvent;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;

public abstract class PlayerGameEvent extends GameEvent {
   private final Gamer gamer;

   public PlayerGameEvent(Gamer var1) {
      super(var1.getGame());
      this.gamer = var1;
   }

   public Player getPlayer() {
      return this.gamer.toPlayer();
   }

   public Gamer getGamer() {
      return this.gamer;
   }
}
