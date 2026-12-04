package ro.fr33styler.arcade.engine.setup;

public interface SetupStep {
   void c();

   default boolean d() {
      return false;
   }
}
