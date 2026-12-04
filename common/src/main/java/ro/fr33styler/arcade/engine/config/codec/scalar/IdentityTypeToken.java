package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class IdentityTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      return var2;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      Class var3 = ConfigurationReflection.a(var1.getField().getGenericType());
      return var3.isInstance(var2) ? var2 : var1.getField().get();
   }
}
