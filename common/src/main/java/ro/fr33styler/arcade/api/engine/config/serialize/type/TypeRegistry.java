package ro.fr33styler.arcade.api.engine.config.serialize.type;

public interface TypeRegistry {
   void register(Class<?> var1, TypeToken var2);

   default void register(Class<?> var1, Class<?> var2, TypeToken var3) {
      this.register(var1, var3);
      this.register(var2, var3);
   }

   TypeToken get(Class<?> var1, String var2);
}
