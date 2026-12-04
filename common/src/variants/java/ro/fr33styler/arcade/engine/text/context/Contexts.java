package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

public class Contexts {
   public static Context a(Context var0, BaseGamer[] var1) {
      return new PodiumContext(var0, var1);
   }

   public static Context a(VariableProvider var0) {
      return new FunctionalContext(var0, var0x -> null);
   }

   public static Context a(Context var0, VariableProvider var1) {
      return new OverlayContext(var0, var1, var0x -> null);
   }

   public static Context a(ConditionProvider var0) {
      return new FunctionalContext(var0x -> null, var0);
   }
}
