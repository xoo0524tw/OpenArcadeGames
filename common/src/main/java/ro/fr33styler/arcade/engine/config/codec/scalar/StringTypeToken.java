package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.support.text.Strings;

import org.apache.commons.lang.ArrayUtils;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class StringTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return Strings.stripHexColors(obj.toString()).replace('§', '&');
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      return Strings.colorize(obj.toString());
   }

   public boolean canModify(SettingField settingField, Object obj) {
      AllowedStrings allowedStrings = (AllowedStrings)settingField.getAnnotation(AllowedStrings.class);
      return allowedStrings == null || ArrayUtils.contains(allowedStrings.value(), obj.toString());
   }
}
