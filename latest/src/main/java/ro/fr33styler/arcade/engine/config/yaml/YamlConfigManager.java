package ro.fr33styler.arcade.engine.config.yaml;

import ro.fr33styler.arcade.engine.config.registry.DefaultTypeRegistry;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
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
   private final BasicLogger a = new BasicLogger("ConfigManager");
   private final DefaultTypeRegistry b = new DefaultTypeRegistry(this);

   public BasicLogger getLogger() {
      return this.a;
   }

   public DefaultTypeRegistry getTypeRegistry() {
      return this.b;
   }

   public void tryLoad(Configuration var1, File var2) {
      try {
         this.re$load(var1, var2);
      } catch (InvalidConfigException var4) {
         this.a.sendError(var4.getMessage());
      }
   }

   public void load(Configuration var1, File var2) {
      if (var2.exists()) {
         YamlConfiguration var3 = new YamlConfiguration();

         try {
            var3.load(var2);
            this.load(var1, var3);
         } catch (Exception var5) {
            throw GenericTypeValidation.re$propagate(new InvalidConfigException("The file '" + var2.getName() + "' has failed to load: " + var5.getMessage(), var5));
         }
      }

      this.save(var1, var2);
   }

   public void tryLoadFromString(Configuration var1, String var2) {
      try {
         this.re$loadFromString(var1, var2);
      } catch (InvalidConfigException var4) {
         this.a.sendError(var4.getMessage());
      }
   }

   public void loadFromString(Configuration var1, String var2) {
      YamlConfiguration var3 = new YamlConfiguration();

      try {
         var3.loadFromString(var2);
         this.load(var1, var3);
      } catch (InvalidConfigurationException var5) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The contents could not be read: " + var5.getMessage(), var5));
      }
   }

   public void tryLoad(Configuration var1, ConfigurationSection var2) {
      try {
         this.re$load(var1, var2);
      } catch (InvalidConfigException var4) {
         this.a.sendError("The section '" + var2.getName() + "' has failed to load: " + var4.getMessage());
      }
   }

   public void load(Configuration var1, ConfigurationSection var2) {
      for (SettingField var4 : SettingField.allOf(var1)) {
         String var5 = var4.getId();
         Object var6 = var2.get(var5);
         if (var6 != null) {
            try {
               TypeToken var7 = this.re$get(var4.getType(), var5);
               if (var7.canModify(var4, var6)) {
                  var4.set(var7.deserialize(new TypeContext(var2, this.b, var4), var6));
               }
            } catch (InvalidConfigException var8) {
               throw GenericTypeValidation.re$propagate(new InvalidConfigException("The setting '" + var5 + "' failed to deserialize: " + var8.getMessage(), var8));
            }
         }
      }
   }

   public void trySave(Configuration var1, File var2) {
      try {
         this.re$save(var1, var2);
      } catch (InvalidConfigException var4) {
         this.a.sendError(var4.getMessage());
      }
   }

   public void save(Configuration var1, File var2) {
      try {
         YamlConfiguration var3 = new YamlConfiguration();
         this.save(var1, var3);
         var3.save(var2);
      } catch (IOException var4) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The file '" + var2.getName() + "' has failed to save", var4));
      }
   }

   public String trySaveToString(Configuration var1) {
      try {
         return this.re$saveToString(var1);
      } catch (InvalidConfigException var3) {
         this.a.sendError(var3.getMessage());
         return null;
      }
   }

   public String saveToString(Configuration var1) {
      YamlConfiguration var2 = new YamlConfiguration();
      this.save(var1, var2);
      return var2.saveToString();
   }

   public void trySave(Configuration var1, ConfigurationSection var2) {
      try {
         this.re$save(var1, var2);
      } catch (InvalidConfigException var4) {
         this.a.sendError("The section '" + var2.getName() + "' has failed to save: " + var4.getMessage());
      }
   }

   public void save(Configuration var1, ConfigurationSection var2) {
      for (SettingField var4 : SettingField.allOf(var1)) {
         String var5 = var4.getId();
         Object var6 = var4.get();
         if (var6 != null) {
            try {
               TypeToken var7 = this.re$get(var4.getType(), var5);
               var2.set(var5, var7.serialize(new TypeContext(var2, this.b, var4), var6));
               if (var4.getComments() != null) {
                  var2.setComments(var5, List.of(var4.getComments()));
               }
            } catch (InvalidConfigException var8) {
               throw GenericTypeValidation.re$propagate(new InvalidConfigException("The setting '" + var5 + "' failed to serialize: " + var8.getMessage(), var8));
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
      return this.b.get(type, id);
   }
}
