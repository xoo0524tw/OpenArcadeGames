package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.api.engine.text.Context;

class FunctionalContext implements Context {
   private final VariableProvider variableProvider;
   private final ConditionProvider conditionProvider;

   public FunctionalContext(VariableProvider variableProvider2, ConditionProvider conditionProvider2) {
      this.variableProvider = variableProvider2;
      this.conditionProvider = conditionProvider2;
   }

   public String getVariable(String text) {
      return this.variableProvider.getVariable(text);
   }

   public Boolean getCondition(String text) {
      return this.conditionProvider.getConditional(text);
   }
}
