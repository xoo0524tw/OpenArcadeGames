package ro.fr33styler.arcade.engine.config.codec.bukkit;

import ro.fr33styler.arcade.engine.config.validation.GenericTypeValidation;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.Block;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;

public class BlockTypeToken implements TypeToken {
   public Object serialize(TypeContext var1, Object var2) {
      Block var3 = (Block)var2;
      return var3.getWorld().getName() + "," + var3.getX() + "," + var3.getY() + "," + var3.getZ();
   }

   public Object deserialize(TypeContext var1, Object var2) {
      String[] var3 = var2.toString().split(",");
      if (var3.length != 4) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("Must have 4 elements!"));
      }

      World var4 = Bukkit.getWorld(var3[0]);
      if (var4 == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The world is invalid!"));
      }

      try {
         int var5 = Integer.parseInt(var3[1]);
         int var6 = Integer.parseInt(var3[2]);
         int var7 = Integer.parseInt(var3[3]);
         return var4.getBlockAt(var5, var6, var7);
      } catch (NumberFormatException var8) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", var8));
      }
   }
}
