package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.text.parse.TextParser;

import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class TextTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return obj.toString();
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      return TextParser.parse(obj.toString());
   }
}
