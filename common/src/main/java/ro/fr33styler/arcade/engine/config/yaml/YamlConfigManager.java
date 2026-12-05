package ro.fr33styler.arcade.engine.config.yaml;

import ro.fr33styler.arcade.engine.config.registry.DefaultTypeRegistry;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.SettingField;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;

public class YamlConfigManager implements ConfigManager {
   private final BasicLogger logger = new BasicLogger("ConfigManager");
   private final DefaultTypeRegistry defaultTypeRegistry = new DefaultTypeRegistry(this);

   public BasicLogger getLogger() {
      return this.logger;
   }

   public DefaultTypeRegistry getTypeRegistry() {
      return this.defaultTypeRegistry;
   }

   public void tryLoad(Configuration configuration, File file) {
      try {
         this.re$load(configuration, file);
      } catch (InvalidConfigException ex) {
         this.logger.sendError(ex.getMessage());
      }
   }

   public void load(Configuration configuration, File file) {
      if (file.exists()) {
         YamlConfiguration yamlConfiguration = new YamlConfiguration();

         try {
            yamlConfiguration.load(file);
            this.load(configuration, yamlConfiguration);
         } catch (Exception ex) {
            throw GenericTypeValidation.re$propagate(new InvalidConfigException("The file '" + file.getName() + "' has failed to load: " + ex.getMessage(), ex));
         }
      }

      this.save(configuration, file);
   }

   public void tryLoadFromString(Configuration configuration, String text) {
      try {
         this.re$loadFromString(configuration, text);
      } catch (InvalidConfigException ex) {
         this.logger.sendError(ex.getMessage());
      }
   }

   public void loadFromString(Configuration configuration, String text) {
      YamlConfiguration yamlConfiguration = new YamlConfiguration();

      try {
         yamlConfiguration.loadFromString(text);
         this.load(configuration, yamlConfiguration);
      } catch (InvalidConfigurationException ex) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The contents could not be read: " + ex.getMessage(), ex));
      }
   }

   public void tryLoad(Configuration configuration, ConfigurationSection configurationSection) {
      try {
         this.re$load(configuration, configurationSection);
      } catch (InvalidConfigException ex) {
         this.logger.sendError("The section '" + configurationSection.getName() + "' has failed to load: " + ex.getMessage());
      }
   }

   public void load(Configuration configuration, ConfigurationSection configurationSection) {
      for (SettingField settingField : SettingField.allOf(configuration)) {
         String text = settingField.getId();
         Object obj = configurationSection.get(text);
         if (obj != null) {
            try {
               TypeToken typeToken = this.re$get(settingField.getType(), text);
               if (typeToken.canModify(settingField, obj)) {
                  settingField.set(typeToken.deserialize(new TypeContext(configurationSection, this.defaultTypeRegistry, settingField), obj));
               }
            } catch (InvalidConfigException ex) {
               throw GenericTypeValidation.re$propagate(new InvalidConfigException("The setting '" + text + "' failed to deserialize: " + ex.getMessage(), ex));
            }
         }
      }
   }

   public void trySave(Configuration configuration, File file) {
      try {
         this.re$save(configuration, file);
      } catch (InvalidConfigException ex) {
         this.logger.sendError(ex.getMessage());
      }
   }

   public void save(Configuration configuration, File file) {
      try {
         YamlConfiguration yamlConfiguration = new YamlConfiguration();
         this.save(configuration, yamlConfiguration);
         yamlConfiguration.save(file);
      } catch (IOException ex) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The file '" + file.getName() + "' has failed to save", ex));
      }
   }

   public String trySaveToString(Configuration configuration) {
      try {
         return this.re$saveToString(configuration);
      } catch (InvalidConfigException ex) {
         this.logger.sendError(ex.getMessage());
         return null;
      }
   }

   public String saveToString(Configuration configuration) {
      YamlConfiguration yamlConfiguration = new YamlConfiguration();
      this.save(configuration, yamlConfiguration);
      return yamlConfiguration.saveToString();
   }

   public void trySave(Configuration configuration, ConfigurationSection configurationSection) {
      try {
         this.re$save(configuration, configurationSection);
      } catch (InvalidConfigException ex) {
         this.logger.sendError("The section '" + configurationSection.getName() + "' has failed to save: " + ex.getMessage());
      }
   }

   public void save(Configuration configuration, ConfigurationSection configurationSection) {
      for (SettingField settingField : SettingField.allOf(configuration)) {
         String text = settingField.getId();
         Object obj = settingField.get();
         if (obj != null) {
            try {
               TypeToken typeToken = this.re$get(settingField.getType(), text);
               configurationSection.set(text, typeToken.serialize(new TypeContext(configurationSection, this.defaultTypeRegistry, settingField), obj));
               if (settingField.getComments() != null && VersionAdapters.isInitialized()) {
                  VersionAdapters.get().setConfigComments(configurationSection, text, List.of(settingField.getComments()));
               }
            } catch (InvalidConfigException ex) {
               throw GenericTypeValidation.re$propagate(new InvalidConfigException("The setting '" + text + "' failed to serialize: " + ex.getMessage(), ex));
            }
         }
      }
   }
   private void re$load(Configuration configuration, File file) throws InvalidConfigException {
      this.load(configuration, file);
   }
   private void re$load(Configuration configuration, ConfigurationSection section) throws InvalidConfigException {
      this.load(configuration, section);
   }
   private void re$loadFromString(Configuration configuration, String text) throws InvalidConfigException {
      this.loadFromString(configuration, text);
   }
   private void re$save(Configuration configuration, File file) throws InvalidConfigException {
      this.save(configuration, file);
   }
   private void re$save(Configuration configuration, ConfigurationSection section) throws InvalidConfigException {
      this.save(configuration, section);
   }
   private String re$saveToString(Configuration configuration) throws InvalidConfigException {
      return this.saveToString(configuration);
   }
   private TypeToken re$get(Class<?> type, String id) throws InvalidConfigException {
      return this.defaultTypeRegistry.get(type, id);
   }
}
