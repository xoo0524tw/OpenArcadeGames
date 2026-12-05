package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class LocationTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      Location location = (Location)obj;
      String text = Strings.formatFixedDecimal(location.getX(), 2);
      String text2 = Strings.formatFixedDecimal(location.getY(), 2);
      String text3 = Strings.formatFixedDecimal(location.getZ(), 2);
      String text4 = Strings.formatFixedDecimal(location.getYaw(), 2);
      String text5 = Strings.formatFixedDecimal(location.getPitch(), 2);
      return location.getWorld().getName() + "," + text + "," + text2 + "," + text3 + "," + text4 + "," + text5;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      String[] texts = obj.toString().split(",");
      if (texts.length != 6) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("Must have 6 elements!"));
      }

      World world = Bukkit.getWorld(texts[0]);
      if (world == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The world is invalid!"));
      }

      try {
         double doubleVal = Double.parseDouble(texts[1]);
         double doubleVal2 = Double.parseDouble(texts[2]);
         double doubleVal3 = Double.parseDouble(texts[3]);
         float floatVal = Float.parseFloat(texts[4]);
         float floatVal2 = Float.parseFloat(texts[5]);
         return new Location(world, doubleVal, doubleVal2, doubleVal3, floatVal, floatVal2);
      } catch (NumberFormatException ex) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", ex));
      }
   }
}
