package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class SoundTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      Sound sound = (Sound)obj;
      return sound.getKey().getKey();
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      Sound sound = (Sound)Registry.SOUNDS.get(NamespacedKey.minecraft(obj.toString()));
      if (sound == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The sound is invalid!"));
      } else {
         return sound;
      }
   }
}
