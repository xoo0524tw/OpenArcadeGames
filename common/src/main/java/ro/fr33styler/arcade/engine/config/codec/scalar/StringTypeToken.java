package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.support.text.Strings;

import org.apache.commons.lang.ArrayUtils;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class StringTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      return Strings.c(var2.toString()).replace('§', '&');
   }

   public Object deserialize(TypeContext var1, Object var2) {
      return Strings.a(var2.toString());
   }

   public boolean canModify(SettingField var1, Object var2) {
      AllowedStrings var3 = (AllowedStrings)var1.getAnnotation(AllowedStrings.class);
      return var3 == null || ArrayUtils.contains(var3.value(), var2.toString());
   }
}
