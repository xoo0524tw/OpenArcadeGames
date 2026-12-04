package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.api.engine.text.Context;

class FunctionalContext implements Context {
   private final VariableProvider a;
   private final ConditionProvider b;

   public FunctionalContext(VariableProvider var1, ConditionProvider var2) {
      this.a = var1;
      this.b = var2;
   }

   public String getVariable(String var1) {
      return this.a.getVariable(var1);
   }

   public Boolean getCondition(String var1) {
      return this.b.getConditional(var1);
   }
}
