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
   public Object serialize(TypeContext var1, Object var2) {
      Location var3 = (Location)var2;
      String var4 = Strings.a(var3.getX(), 2);
      String var5 = Strings.a(var3.getY(), 2);
      String var6 = Strings.a(var3.getZ(), 2);
      String var7 = Strings.a(var3.getYaw(), 2);
      String var8 = Strings.a(var3.getPitch(), 2);
      return var3.getWorld().getName() + "," + var4 + "," + var5 + "," + var6 + "," + var7 + "," + var8;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      String[] var3 = var2.toString().split(",");
      if (var3.length != 6) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("Must have 6 elements!"));
      }

      World var4 = Bukkit.getWorld(var3[0]);
      if (var4 == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The world is invalid!"));
      }

      try {
         double var5 = Double.parseDouble(var3[1]);
         double var7 = Double.parseDouble(var3[2]);
         double var9 = Double.parseDouble(var3[3]);
         float var11 = Float.parseFloat(var3[4]);
         float var12 = Float.parseFloat(var3[5]);
         return new Location(var4, var5, var7, var9, var11, var12);
      } catch (NumberFormatException var13) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", var13));
      }
   }
}
