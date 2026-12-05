package ro.fr33styler.arcade.engine.setup;

public interface ChatSetupStep extends SetupStep {
   void onChatInput(String var1);

   default boolean onCommandInput(String text) {
      return false;
   }
}
