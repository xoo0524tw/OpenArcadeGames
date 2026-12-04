package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class CharacterTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      return var2;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      return var2 instanceof String var3 && var3.length() == 1 ? var3.charAt(0) : var1.getField().get();
   }
}
