package ro.fr33styler.arcade.api.engine.config.serialize.type;

import ro.fr33styler.arcade.api.engine.config.SettingField;

public interface TypeToken {
   Object serialize(TypeContext var1, Object var2);

   Object deserialize(TypeContext var1, Object var2);

   default boolean canModify(SettingField var1, Object var2) {
      return true;
   }
}
