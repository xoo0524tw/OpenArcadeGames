package ro.fr33styler.arcade.engine.config.codec.collection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class ArrayTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      TypeToken typeToken = this.resolveComponentToken(typeContext);
      ArrayList list = new ArrayList();

      for (Object obj2 : (Object[])obj) {
         list.add(typeToken.serialize(new TypeContext(typeContext), obj2));
      }

      return list;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      Object[] objs = (Object[])ConfigurationReflection.getOrCreateArray(typeContext.getField());
      if (obj instanceof List var4) {
         TypeToken typeToken = this.resolveComponentToken(typeContext);
         ArrayList list = new ArrayList();

         for (Object obj2 : var4) {
            Object obj3 = typeToken.deserialize(new TypeContext(typeContext), obj2);
            if (typeToken.canModify(typeContext.getField(), obj3)) {
               list.add(obj3);
            }
         }

         return list.toArray(objs);
      } else {
         return objs;
      }
   }

   private TypeToken resolveComponentToken(TypeContext typeContext) {
      Class clazz = ConfigurationReflection.resolveRawClass(typeContext.getField().getGenericType());
      return typeContext.getRegistry().get(clazz, typeContext.getField().getId());
   }
}
