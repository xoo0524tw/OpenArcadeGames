package ro.fr33styler.arcade.support.reflect;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.lang.reflect.Field;

public class Reflection {
   public static Field a(Class<?> var0, Class<?> var1) {
      for (Field var5 : var0.getDeclaredFields()) {
         if (var5.getType() == var1) {
            var5.setAccessible(true);
            return var5;
         }
      }

      throw new IllegalArgumentException("No such field type!");
   }

   public static Field a(Class<?> var0, String var1) {
      for (Field var5 : var0.getDeclaredFields()) {
         if (var5.getName().equals(var1)) {
            var5.setAccessible(true);
            return var5;
         }
      }

      throw new IllegalArgumentException("No such field type!");
   }

   public static <T> T a(Field var0, Object var1) {
      try {
         return (T)var0.get(var1);
      } catch (IllegalAccessException failure) {
         throw GenericTypeValidation.re$propagate(failure);
      }
   }
}
