package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class IdentityTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return obj;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      Class clazz = ConfigurationReflection.resolveRawClass(typeContext.getField().getGenericType());
      return clazz.isInstance(obj) ? obj : typeContext.getField().get();
   }
}
