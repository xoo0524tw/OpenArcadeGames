package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class BooleanTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return obj;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      if (obj instanceof String var3) {
         return Boolean.valueOf(var3);
      } else {
         return obj instanceof Boolean ? obj : typeContext.getField().get();
      }
   }
}
