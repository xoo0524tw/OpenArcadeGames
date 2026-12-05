package ro.fr33styler.arcade.engine.config.registry;

import ro.fr33styler.arcade.engine.config.codec.bukkit.BlockTypeToken;
import ro.fr33styler.arcade.engine.config.codec.bukkit.CuboidTypeToken;
import ro.fr33styler.arcade.engine.config.codec.bukkit.LocationTypeToken;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.engine.config.codec.bukkit.TextTypeToken;
import ro.fr33styler.arcade.engine.config.codec.collection.ArrayTypeToken;
import ro.fr33styler.arcade.engine.config.codec.collection.CollectionTypeToken;
import ro.fr33styler.arcade.engine.config.codec.collection.MapTypeToken;
import ro.fr33styler.arcade.engine.config.codec.reflection.ConfigurationTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.BooleanTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.CharacterTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.DoubleTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.EnumTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.FloatTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.IdentityTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.IntegerTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.LongTypeToken;
import ro.fr33styler.arcade.engine.config.codec.scalar.StringTypeToken;
import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeRegistry;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class DefaultTypeRegistry implements TypeRegistry {
   private final Map<Class<?>, TypeToken> map = new HashMap<>();

   public DefaultTypeRegistry(ConfigManager configManager) {
      this.registerScalarTokens();
      this.registerComplexTokens(configManager);
   }

   private void registerScalarTokens() {
      this.register(boolean.class, Boolean.class, new BooleanTypeToken());
      this.register(int.class, Integer.class, new IntegerTypeToken());
      this.register(long.class, Long.class, new LongTypeToken());
      this.register(float.class, Float.class, new FloatTypeToken());
      this.register(double.class, Double.class, new DoubleTypeToken());
      this.register(char.class, Character.class, new CharacterTypeToken());
      this.register(String.class, new StringTypeToken());
   }

   private void registerComplexTokens(ConfigManager configManager) {
      this.register(Block.class, new BlockTypeToken());
      this.register(Location.class, new LocationTypeToken());
      this.register(Enum.class, new EnumTypeToken());
      this.register(Cuboid.class, new CuboidTypeToken());
      this.register(Text.class, new TextTypeToken());
      this.register(Collection.class, new CollectionTypeToken());
      this.register(Map.class, new MapTypeToken());
      this.register(Object[].class, new ArrayTypeToken());
      if (VersionAdapters.isInitialized()) {
         VersionAdapters.get().registerVariantTypeTokens(this);
      }
      this.register(Configuration.class, new ConfigurationTypeToken(configManager));
      this.register(ConfigurationSerializable.class, new IdentityTypeToken());
   }

   public void register(Class<?> clazz, TypeToken typeToken) {
      this.map.put(clazz, typeToken);
   }

   private Class<?> resolveRegisteredType(Class<?> clazz) {
      if (this.map.containsKey(clazz)) {
         return clazz;
      }

      for (Class clazz2 : this.map.keySet()) {
         if (clazz2.isAssignableFrom(clazz)) {
            return clazz2;
         }
      }

      return clazz;
   }

   public TypeToken get(Class<?> clazz, String text) {
      TypeToken typeToken = this.map.get(this.resolveRegisteredType(clazz));
      if (typeToken == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The type for the setting '" + text + "' is not registered!"));
      } else {
         return typeToken;
      }
   }
}
