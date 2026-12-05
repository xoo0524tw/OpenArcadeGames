package ro.fr33styler.arcade.engine.config.codec.collection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class CollectionTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      TypeToken typeToken = this.resolveElementToken(typeContext);
      ArrayList list = new ArrayList();

      for (Object obj2 : (Collection)obj) {
         list.add(typeToken.serialize(new TypeContext(typeContext), obj2));
      }

      return list;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      Collection collection = ConfigurationReflection.getOrCreateCollection(typeContext.getField());
      if (obj instanceof List var4) {
         TypeToken typeToken = this.resolveElementToken(typeContext);
         collection.clear();

         for (Object obj2 : var4) {
            Object obj3 = typeToken.deserialize(new TypeContext(typeContext), obj2);
            if (typeToken.canModify(typeContext.getField(), obj3)) {
               collection.add(obj3);
            }
         }
      }

      return collection;
   }

   private TypeToken resolveElementToken(TypeContext typeContext) {
      Type[] types = typeContext.getField().getGenericParameters();
      GenericTypeValidation.validateListGenericTypes(types);
      Class clazz = ConfigurationReflection.resolveRawClass(types[0]);
      typeContext.setField(typeContext.getField().modifiedClone(types[0]));
      return typeContext.getRegistry().get(clazz, typeContext.getField().getId());
   }
}
