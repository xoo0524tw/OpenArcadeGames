package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

public class Contexts {
   public static Context a(Context context, BaseGamer[] baseGamers) {
      return new PodiumContext(context, baseGamers);
   }

   public static Context a(VariableProvider variableProvider) {
      return new FunctionalContext(variableProvider, text -> null);
   }

   public static Context a(Context context, VariableProvider variableProvider) {
      return new OverlayContext(context, variableProvider, text -> null);
   }

   public static Context a(ConditionProvider conditionProvider) {
      return new FunctionalContext(text -> null, conditionProvider);
   }
}
