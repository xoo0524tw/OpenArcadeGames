package ro.fr33styler.arcade.engine.setup;

public interface SetupStep {
   void sendInstructions();

   default boolean usesSelectionTool() {
      return false;
   }
}
