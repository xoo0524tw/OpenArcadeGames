package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.text.parse.TextParser;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class TextTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      return var2.toString();
   }

   public Object deserialize(TypeContext var1, Object var2) {
      return TextParser.a(var2.toString());
   }
}
