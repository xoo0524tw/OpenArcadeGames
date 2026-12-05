package ro.fr33styler.arcade.engine.game.action;

public enum GameAction {
   CLICK,
   DAMAGE,
   ATTACK,
   HUNGER,
   INTERACT,
   ENTITY_INTERACT,
   ITEM_DROP,
   ITEM_PICKUP,
   BLOCK_BREAK,
   BLOCK_PLACE,
   HEALTH_REGAIN;

   private static final GameAction[] VALUES = {
      CLICK, DAMAGE, ATTACK, HUNGER, INTERACT, ENTITY_INTERACT,
      ITEM_DROP, ITEM_PICKUP, BLOCK_BREAK, BLOCK_PLACE, HEALTH_REGAIN
   };
}
