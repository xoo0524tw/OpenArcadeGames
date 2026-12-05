package ro.fr33styler.arcade.engine.config.codec.reflection;

import ro.fr33styler.arcade.engine.config.reflection.ConfigurationReflection;

import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class ConfigurationTypeToken implements TypeToken {
   private final ConfigManager configManager;

   public ConfigurationTypeToken(ConfigManager configManager2) {
      this.configManager = configManager2;
   }

   public Object serialize(TypeContext typeContext, Object obj) {
      ConfigurationSection configurationSection = typeContext.getSection().createSection(typeContext.getField().getId());
      this.configManager.save((Configuration)obj, configurationSection);
      return configurationSection;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      Configuration configuration = (Configuration)ConfigurationReflection.getOrCreateConfiguration(typeContext.getField());
      if (obj instanceof ConfigurationSection var4) {
         this.configManager.load(configuration, var4);
      }

      return configuration;
   }
}
