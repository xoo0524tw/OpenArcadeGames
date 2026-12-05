package ro.fr33styler.arcade.support.reflect;

import java.lang.reflect.Field;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

public class Reflection {
   public static Field findFieldByType(Class<?> clazz, Class<?> fieldType) {
      for (Field field : clazz.getDeclaredFields()) {
         if (field.getType() == fieldType) {
            field.setAccessible(true);
            return field;
         }
      }

      throw new IllegalArgumentException("No such field type!");
   }

   public static Field findFieldByName(Class<?> clazz, String name) {
      for (Field field : clazz.getDeclaredFields()) {
         if (field.getName().equals(name)) {
            field.setAccessible(true);
            return field;
         }
      }

      throw new IllegalArgumentException("No such field type!");
   }

   @SuppressWarnings("unchecked")
   public static <T> T getFieldValue(Field field, Object obj) {
      try {
         return (T)field.get(obj);
      } catch (IllegalAccessException failure) {
         throw GenericTypeValidation.re$propagate(failure);
      }
   }
}
