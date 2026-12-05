package ro.fr33styler.arcade.engine.config.codec.collection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class MapTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      TypeToken typeToken = this.resolveValueToken(typeContext);
      typeContext.setSection(typeContext.getSection().createSection(typeContext.getField().getId()));
      LinkedHashMap linkedHashMap = new LinkedHashMap();

      for (Entry<?, ?> entry : ((Map<?, ?>)obj).entrySet()) {
         Object obj2 = typeToken.serialize(new TypeContext(typeContext), entry.getValue());
         linkedHashMap.put(entry.getKey().toString(), obj2);
      }

      return linkedHashMap;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      Map map = ConfigurationReflection.getOrCreateMap(typeContext.getField());
      if (obj instanceof ConfigurationSection var4) {
         TypeToken typeToken = this.resolveValueToken(typeContext);
         typeContext.setSection(var4);
         map.clear();

         for (String text : var4.getKeys(false)) {
            Object obj2 = typeToken.deserialize(new TypeContext(typeContext), var4.get(text));
            if (typeToken.canModify(typeContext.getField(), obj2)) {
               map.put(text, obj2);
            }
         }
      }

      return map;
   }

   private TypeToken resolveValueToken(TypeContext typeContext) {
      Type[] types = typeContext.getField().getGenericParameters();
      GenericTypeValidation.validateMapGenericTypes(types);
      Class clazz = ConfigurationReflection.resolveRawClass(types[1]);
      TypeToken typeToken = typeContext.getRegistry().get(clazz, typeContext.getField().getId());
      typeContext.setField(typeContext.getField().modifiedClone(types[1]));
      return typeToken;
   }
}
