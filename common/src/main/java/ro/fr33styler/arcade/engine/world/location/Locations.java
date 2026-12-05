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
   public static boolean a(Location location, Location location2) {
      boolean flag = location.getBlockX() == location2.getBlockX();
      boolean flag2 = location.getBlockY() == location2.getBlockY();
      boolean flag3 = location.getBlockZ() == location2.getBlockZ();
      return flag && flag2 && flag3;
   }

   public static boolean a(Location location, Location location2, double doubleVal) {
      double doubleVal2 = c(location, location2);
      return doubleVal2 <= 2.0 && location.getY() >= location2.getY() - 0.9 && location.getY() <= location2.getY() + doubleVal + 0.2;
   }

   public static double b(Location location, Location location2) {
      return location.getWorld() == location2.getWorld() ? location.distanceSquared(location2) : Double.MAX_VALUE;
   }

   public static double c(Location location, Location location2) {
      if (location.getWorld() != location2.getWorld()) {
         return Double.MAX_VALUE;
      }

      double doubleVal = NumberConversions.square(location.getX() - location2.getX());
      double doubleVal2 = NumberConversions.square(location.getZ() - location2.getZ());
      return doubleVal + doubleVal2;
   }

   public static Location a(Location location) {
      return new Location(location.getWorld(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
   }

   public static Location a(World world, Location location) {
      return new Location(world, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
   }

   public static List<Location> a(World world, Collection<Location> collection) {
      ArrayList list = new ArrayList(collection.size());

      for (Location location : collection) {
         list.add(a(world, location));
      }

      return list;
   }

   public static Location d(Location location, Location location2) {
      Validate.isTrue(Objects.equals(location.getWorld(), location2.getWorld()), "The worlds must be the same!");
      double doubleVal = (location.getX() + location2.getX()) / 2.0;
      double doubleVal2 = (location.getY() + location2.getY()) / 2.0;
      double doubleVal3 = (location.getZ() + location2.getZ()) / 2.0;
      return new Location(location.getWorld(), doubleVal, doubleVal2, doubleVal3);
   }
}
