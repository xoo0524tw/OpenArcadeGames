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
   public Object serialize(TypeContext var1, Object var2) {
      return ((Enum)var2).name();
   }

   public Object deserialize(TypeContext var1, Object var2) {
      try {
         Class var3 = ConfigurationReflection.a(var1.getField().getGenericType());
         return Enum.valueOf(var3, var2.toString());
      } catch (IllegalArgumentException var4) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The enum is invalid!", var4));
      }
   }

   public boolean canModify(SettingField var1, Object var2) {
      AllowedStrings var3 = (AllowedStrings)var1.getAnnotation(AllowedStrings.class);
      return var3 == null || ArrayUtils.contains(var3.value(), ((Enum)var2).name());
   }
}
