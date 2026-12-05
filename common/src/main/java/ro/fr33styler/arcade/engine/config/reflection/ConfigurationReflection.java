package ro.fr33styler.arcade.engine.config.reflection;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.SettingField;

public class ConfigurationReflection {
   public static Object getOrCreateConfiguration(SettingField settingField) {
      Class clazz = resolveRawClass(settingField.getGenericType());
      if (settingField.getType() == clazz) {
         Object obj = settingField.get();
         if (obj != null) {
            return obj;
         }
      }

      return settingField.newInstance();
   }

   public static Object getOrCreateArray(SettingField settingField) {
      Class clazz = resolveRawClass(settingField.getGenericType());
      return settingField.getType() == clazz ? settingField.get() : Array.newInstance(clazz, 0);
   }

   public static Collection<Object> getOrCreateCollection(SettingField settingField) {
      Class clazz = resolveRawClass(settingField.getGenericType());
      if (settingField.getType() == clazz) {
         return (Collection<Object>)settingField.get();
      } else if (Set.class.isAssignableFrom(clazz)) {
         return new HashSet<>();
      } else if (List.class.isAssignableFrom(clazz)) {
         return new ArrayList<>();
      } else {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The collection type is not supported!"));
      }
   }

   public static Map<String, Object> getOrCreateMap(SettingField settingField) {
      Class clazz = resolveRawClass(settingField.getGenericType());
      return settingField.getType() == clazz ? (Map)settingField.get() : new HashMap<>();
   }

   public static Class<?> resolveRawClass(Type type) {
      if (type instanceof Class var1) {
         return var1.isArray() ? var1.getComponentType() : var1;
      } else if (type instanceof ParameterizedType var2) {
         return (Class<?>)var2.getRawType();
      } else {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The type cannot be processed!"));
      }
   }
}
