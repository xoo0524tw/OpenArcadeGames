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
   public static Object a(SettingField var0) {
      Class var1 = a(var0.getGenericType());
      if (var0.getType() == var1) {
         Object var2 = var0.get();
         if (var2 != null) {
            return var2;
         }
      }

      return var0.newInstance();
   }

   public static Object b(SettingField var0) {
      Class var1 = a(var0.getGenericType());
      return var0.getType() == var1 ? var0.get() : Array.newInstance(var1, 0);
   }

   public static Collection<Object> c(SettingField var0) {
      Class var1 = a(var0.getGenericType());
      if (var0.getType() == var1) {
         return (Collection<Object>)var0.get();
      } else if (Set.class.isAssignableFrom(var1)) {
         return new HashSet<>();
      } else if (List.class.isAssignableFrom(var1)) {
         return new ArrayList<>();
      } else {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The collection type is not supported!"));
      }
   }

   public static Map<String, Object> d(SettingField var0) {
      Class var1 = a(var0.getGenericType());
      return var0.getType() == var1 ? (Map)var0.get() : new HashMap<>();
   }

   public static Class<?> a(Type var0) {
      if (var0 instanceof Class var1) {
         return var1.isArray() ? var1.getComponentType() : var1;
      } else if (var0 instanceof ParameterizedType var2) {
         return (Class<?>)var2.getRawType();
      } else {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The type cannot be processed!"));
      }
   }
}
