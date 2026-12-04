package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.api.engine.text.Context;

class OverlayContext implements Context {
   private final Context a;
   private final VariableProvider b;
   private final ConditionProvider c;

   public OverlayContext(Context var1, VariableProvider var2, ConditionProvider var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public String getVariable(String var1) {
      String var2 = this.b.getVariable(var1);
      return var2 == null ? this.a.getVariable(var1) : var2;
   }

   public Boolean getCondition(String var1) {
      Boolean var2 = this.c.getConditional(var1);
      return var2 == null ? this.a.getCondition(var1) : var2;
   }
}
