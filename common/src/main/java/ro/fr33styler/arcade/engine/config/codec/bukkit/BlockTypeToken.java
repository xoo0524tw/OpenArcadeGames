package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.Block;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class BlockTypeToken implements TypeToken {
   public Object serialize(TypeContext typeContext, Object obj) {
      Block block = (Block)obj;
      return block.getWorld().getName() + "," + block.getX() + "," + block.getY() + "," + block.getZ();
   }

   public Object deserialize(TypeContext typeContext, Object obj) {
      String[] texts = obj.toString().split(",");
      if (texts.length != 4) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("Must have 4 elements!"));
      }

      World world = Bukkit.getWorld(texts[0]);
      if (world == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The world is invalid!"));
      }

      try {
         int index = Integer.parseInt(texts[1]);
         int index2 = Integer.parseInt(texts[2]);
         int index3 = Integer.parseInt(texts[3]);
         return world.getBlockAt(index, index2, index3);
      } catch (NumberFormatException ex) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", ex));
      }
   }
}
