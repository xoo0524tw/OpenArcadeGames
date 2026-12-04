package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;

import ro.fr33styler.arcade.api.engine.text.Context;

class PodiumContext implements Context {
   private final BaseGamer[] a;
   private final Context b;

   public PodiumContext(Context var1, BaseGamer[] var2) {
      this.b = var1;
      this.a = var2;
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "first" -> this.a.length > 0 ? this.a[0].p() : null;
         case "second" -> this.a.length > 1 ? this.a[1].p() : null;
         case "third" -> this.a.length > 2 ? this.a[2].p() : null;
         default -> this.b.getVariable(var1);
      };
   }

   public Boolean getCondition(String var1) {
      return switch (var1) {
         case "FIRST" -> this.a.length > 0;
         case "SECOND" -> this.a.length > 1;
         case "THIRD" -> this.a.length > 2;
         default -> this.b.getCondition(var1);
      };
   }
}
