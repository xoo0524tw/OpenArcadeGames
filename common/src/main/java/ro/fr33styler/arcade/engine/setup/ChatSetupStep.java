package ro.fr33styler.arcade.engine.setup;

public interface ChatSetupStep extends SetupStep {
   void a(String var1);

   default boolean b(String text) {
      return false;
   }
}
