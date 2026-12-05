package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

public class Contexts {
   public static Context withPodium(Context context, BaseGamer[] baseGamers) {
      return new PodiumContext(context, baseGamers);
   }

   public static Context ofVariables(VariableProvider variableProvider) {
      return new FunctionalContext(variableProvider, text -> null);
   }

   public static Context withVariables(Context context, VariableProvider variableProvider) {
      return new OverlayContext(context, variableProvider, text -> null);
   }

   public static Context ofConditions(ConditionProvider conditionProvider) {
      return new FunctionalContext(text -> null, conditionProvider);
   }
}
