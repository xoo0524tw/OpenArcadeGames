package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class SoundTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      Sound var3 = (Sound)var2;
      return var3.getKey().getKey();
   }

   public Object deserialize(TypeContext var1, Object var2) {
      Sound var3 = (Sound)Registry.SOUNDS.get(NamespacedKey.minecraft(var2.toString()));
      if (var3 == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The sound is invalid!"));
      } else {
         return var3;
      }
   }
}
