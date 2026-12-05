package ro.fr33styler.arcade.engine.text.context;

import ro.fr33styler.arcade.api.engine.text.Context;

class OverlayContext implements Context {
   private final Context context;
   private final VariableProvider variableProvider;
   private final ConditionProvider conditionProvider;

   public OverlayContext(Context context2, VariableProvider variableProvider2, ConditionProvider conditionProvider2) {
      this.context = context2;
      this.variableProvider = variableProvider2;
      this.conditionProvider = conditionProvider2;
   }

   public String getVariable(String text) {
      String text2 = this.variableProvider.getVariable(text);
      return text2 == null ? this.context.getVariable(text) : text2;
   }

   public Boolean getCondition(String text) {
      Boolean booleanValue = this.conditionProvider.getConditional(text);
      return booleanValue == null ? this.context.getCondition(text) : booleanValue;
   }
}
