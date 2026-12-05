package ro.fr33styler.arcade.engine.game.listener;

import ro.fr33styler.arcade.engine.game.action.GameAction;

import java.util.Set;

public interface GameEventHandler {
   Set<GameAction> getBlockedActions();
}
