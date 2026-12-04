package ro.fr33styler.arcade.api.engine.text;

public interface Context {
   default String getVariable(String var1) {
      return null;
   }

   default Boolean getCondition(String var1) {
      return null;
   }
}
