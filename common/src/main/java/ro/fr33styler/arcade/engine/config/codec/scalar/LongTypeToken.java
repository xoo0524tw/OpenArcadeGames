package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedLong;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class LongTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      return obj;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      if (obj instanceof String var6) {
         try {
            return Long.valueOf(var6);
         } catch (NumberFormatException ex) {
            throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", ex));
         }
      } else {
         return obj instanceof Number var3 ? var3.longValue() : typeContext.getField().get();
      }
   }

   public boolean canModify(SettingField settingField, Object obj) {
      BoundedLong boundedLong = (BoundedLong)settingField.getAnnotation(BoundedLong.class);
      if (boundedLong == null) {
         return true;
      }

      Long longValue = (Long)obj;
      return boundedLong.min() <= longValue && boundedLong.max() >= longValue;
   }
}
