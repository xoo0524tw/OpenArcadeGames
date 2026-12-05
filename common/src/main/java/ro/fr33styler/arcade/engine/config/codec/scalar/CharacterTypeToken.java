package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class CharacterTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return obj;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      return obj instanceof String var3 && var3.length() == 1 ? var3.charAt(0) : typeContext.getField().get();
   }
}
