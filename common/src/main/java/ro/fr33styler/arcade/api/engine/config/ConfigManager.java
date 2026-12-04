package ro.fr33styler.arcade.api.engine.config;

import java.io.File;
import org.bukkit.configuration.ConfigurationSection;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeRegistry;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;

public interface ConfigManager {
   BasicLogger getLogger();

   TypeRegistry getTypeRegistry();

   void tryLoad(Configuration var1, File var2);

   void load(Configuration var1, File var2);

   void tryLoadFromString(Configuration var1, String var2);

   void loadFromString(Configuration var1, String var2);

   void tryLoad(Configuration var1, ConfigurationSection var2);

   void load(Configuration var1, ConfigurationSection var2);

   void trySave(Configuration var1, File var2);

   void save(Configuration var1, File var2);

   String trySaveToString(Configuration var1);

   String saveToString(Configuration var1);

   void trySave(Configuration var1, ConfigurationSection var2);

   void save(Configuration var1, ConfigurationSection var2);
}
