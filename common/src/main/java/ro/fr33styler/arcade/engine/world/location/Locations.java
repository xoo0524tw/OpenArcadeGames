package ro.fr33styler.arcade.engine.world.location;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.apache.commons.lang.Validate;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.NumberConversions;

public class Locations {
   public static boolean a(Location var0, Location var1) {
      boolean var2 = var0.getBlockX() == var1.getBlockX();
      boolean var3 = var0.getBlockY() == var1.getBlockY();
      boolean var4 = var0.getBlockZ() == var1.getBlockZ();
      return var2 && var3 && var4;
   }

   public static boolean a(Location var0, Location var1, double var2) {
      double var4 = c(var0, var1);
      return var4 <= 2.0 && var0.getY() >= var1.getY() - 0.9 && var0.getY() <= var1.getY() + var2 + 0.2;
   }

   public static double b(Location var0, Location var1) {
      return var0.getWorld() == var1.getWorld() ? var0.distanceSquared(var1) : Double.MAX_VALUE;
   }

   public static double c(Location var0, Location var1) {
      if (var0.getWorld() != var1.getWorld()) {
         return Double.MAX_VALUE;
      }

      double var2 = NumberConversions.square(var0.getX() - var1.getX());
      double var4 = NumberConversions.square(var0.getZ() - var1.getZ());
      return var2 + var4;
   }

   public static Location a(Location var0) {
      return new Location(var0.getWorld(), var0.getX(), var0.getY(), var0.getZ(), var0.getYaw(), var0.getPitch());
   }

   public static Location a(World var0, Location var1) {
      return new Location(var0, var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
   }

   public static List<Location> a(World var0, Collection<Location> var1) {
      ArrayList var2 = new ArrayList(var1.size());

      for (Location var4 : var1) {
         var2.add(a(var0, var4));
      }

      return var2;
   }

   public static Location d(Location var0, Location var1) {
      Validate.isTrue(Objects.equals(var0.getWorld(), var1.getWorld()), "The worlds must be the same!");
      double var2 = (var0.getX() + var1.getX()) / 2.0;
      double var4 = (var0.getY() + var1.getY()) / 2.0;
      double var6 = (var0.getZ() + var1.getZ()) / 2.0;
      return new Location(var0.getWorld(), var2, var4, var6);
   }
}
