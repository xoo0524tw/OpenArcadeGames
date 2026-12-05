package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import org.apache.commons.lang.ArrayUtils;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.AllowedStrings;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class EnumTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return ((Enum)obj).name();
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      try {
         Class clazz = ConfigurationReflection.resolveRawClass(typeContext.getField().getGenericType());
         return Enum.valueOf(clazz, obj.toString());
      } catch (IllegalArgumentException ex) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The enum is invalid!", ex));
      }
   }

   public boolean canModify(SettingField settingField, Object obj) {
      AllowedStrings allowedStrings = (AllowedStrings)settingField.getAnnotation(AllowedStrings.class);
      return allowedStrings == null || ArrayUtils.contains(allowedStrings.value(), ((Enum)obj).name());
   }
}
