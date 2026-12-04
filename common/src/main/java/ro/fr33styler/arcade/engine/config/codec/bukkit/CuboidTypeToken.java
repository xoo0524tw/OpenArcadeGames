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
   public Object serialize(TypeContext var1, Object var2) {
      Cuboid var3 = (Cuboid)var2;
      Location var4 = var3.b();
      Location var5 = var3.c();
      String var6 = var4.getWorld().getName();
      int var7 = var4.getBlockX();
      int var8 = var4.getBlockY();
      int var9 = var4.getBlockZ();
      int var10 = var5.getBlockX();
      int var11 = var5.getBlockY();
      int var12 = var5.getBlockZ();
      return var6 + "," + var7 + "," + var8 + "," + var9 + "," + var10 + "," + var11 + "," + var12;
   }

   public Object deserialize(TypeContext var1, Object var2) {
      String[] var3 = var2.toString().split(",");
      if (var3.length != 7) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("Must have 7 elements!"));
      }

      World var4 = Bukkit.getWorld(var3[0]);
      if (var4 == null) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The world is invalid!"));
      }

      try {
         int var5 = Integer.parseInt(var3[1]);
         int var6 = Integer.parseInt(var3[2]);
         int var7 = Integer.parseInt(var3[3]);
         int var8 = Integer.parseInt(var3[4]);
         int var9 = Integer.parseInt(var3[5]);
         int var10 = Integer.parseInt(var3[6]);
         return new Cuboid(new Location(var4, var5, var6, var7), new Location(var4, var8, var9, var10));
      } catch (NumberFormatException var11) {
         throw GenericTypeValidation.re$propagate(new InvalidConfigException("The number is invalid!", var11));
      }
   }
}
