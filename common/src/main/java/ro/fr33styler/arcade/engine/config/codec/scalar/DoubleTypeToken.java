package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedDouble;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class DoubleTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return obj;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      if (obj instanceof String var6) {
         try {
            return Double.valueOf(var6);
         } catch (NumberFormatException ex) {
            throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", ex));
         }
      } else {
         return obj instanceof Number var3 ? var3.doubleValue() : typeContext.getField().get();
      }
   }

   public boolean canModify(SettingField settingField, Object obj) {
      BoundedDouble boundedDouble = (BoundedDouble)settingField.getAnnotation(BoundedDouble.class);
      if (boundedDouble == null) {
         return true;
      }

      double doubleVal = ((Number)obj).doubleValue();
      return boundedDouble.min() <= doubleVal && boundedDouble.max() >= doubleVal;
   }
}
