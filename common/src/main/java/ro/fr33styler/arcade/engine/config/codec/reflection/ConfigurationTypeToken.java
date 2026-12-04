package ro.fr33styler.arcade.engine.config.codec.reflection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;

import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class ConfigurationTypeToken implements TypeToken {
   private final ConfigManager a;

   public ConfigurationTypeToken(ConfigManager var1) {
      this.a = var1;
   }

   public Object serialize(TypeContext var1, Object var2) {
      ConfigurationSection var3 = var1.getSection().createSection(var1.getField().getId());
      this.a.save((Configuration)var2, var3);
      return var3;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      Configuration var3 = (Configuration)ConfigurationReflection.a(var1.getField());
      if (var2 instanceof ConfigurationSection var4) {
         this.a.load(var3, var4);
      }

      return var3;
   }
}
