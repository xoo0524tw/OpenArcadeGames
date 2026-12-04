package ro.fr33styler.arcade.engine.config.codec.scalar;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.annotation.bounded.BoundedInteger;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class IntegerTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      return var2;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      if (var2 instanceof String var6) {
         try {
            return Integer.valueOf(var6);
         } catch (NumberFormatException var5) {
            throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", var5));
         }
      } else {
         return var2 instanceof Number var3 ? var3.intValue() : var1.getField().get();
      }
   }

   public boolean canModify(SettingField var1, Object var2) {
      BoundedInteger var3 = (BoundedInteger)var1.getAnnotation(BoundedInteger.class);
      if (var3 == null) {
         return true;
      }

      Integer var4 = (Integer)var2;
      return var3.min() <= var4 && var3.max() >= var4;
   }
}
