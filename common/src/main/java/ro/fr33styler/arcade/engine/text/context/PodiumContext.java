package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

class PodiumContext implements Context {
   private final BaseGamer[] gamers;
   private final Context context;

   public PodiumContext(Context context2, BaseGamer[] gamers2) {
      this.context = context2;
      this.gamers = gamers2;
   }

   public String getVariable(String text) {
      return switch (text) {
         case "first" -> this.gamers.length > 0 ? this.gamers[0].getName() : null;
         case "second" -> this.gamers.length > 1 ? this.gamers[1].getName() : null;
         case "third" -> this.gamers.length > 2 ? this.gamers[2].getName() : null;
         default -> this.context.getVariable(text);
      };
   }

   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> this.gamers.length > 0;
         case "SECOND" -> this.gamers.length > 1;
         case "THIRD" -> this.gamers.length > 2;
         default -> this.context.getCondition(text);
      };
   }
}
