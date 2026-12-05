package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;
import ro.fr33styler.arcade.engine.world.region.Cuboid;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class CuboidTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      Cuboid cuboid = (Cuboid)obj;
      Location location = cuboid.getMin();
      Location location2 = cuboid.getMax();
      String text = location.getWorld().getName();
      int index = location.getBlockX();
      int index2 = location.getBlockY();
      int index3 = location.getBlockZ();
      int index4 = location2.getBlockX();
      int index5 = location2.getBlockY();
      int index6 = location2.getBlockZ();
      return text + "," + index + "," + index2 + "," + index3 + "," + index4 + "," + index5 + "," + index6;
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      String[] texts = obj.toString().split(",");
      if (texts.length != 7) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("Must have 7 elements!"));
      }

      World world = Bukkit.getWorld(texts[0]);
      if (world == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The world is invalid!"));
      }

      try {
         int index = Integer.parseInt(texts[1]);
         int index2 = Integer.parseInt(texts[2]);
         int index3 = Integer.parseInt(texts[3]);
         int index4 = Integer.parseInt(texts[4]);
         int index5 = Integer.parseInt(texts[5]);
         int index6 = Integer.parseInt(texts[6]);
         return new Cuboid(new Location(world, index, index2, index3), new Location(world, index4, index5, index6));
      } catch (NumberFormatException ex) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", ex));
      }
   }
}
