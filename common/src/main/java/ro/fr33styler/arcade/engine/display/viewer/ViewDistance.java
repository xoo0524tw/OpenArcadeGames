package ro.fr33styler.arcade.engine.display.viewer;

import ro.fr33styler.arcade.engine.world.location.Locations;

import java.util.Collection;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class ViewDistance {
   public static <T> T findTarget(Location location, Collection<T> collection, Function<T, Location> function) {
      Vector vector = location.getDirection();

      for (int index = 0; index < 20; index++) {
         location.add(vector);
         T obj = null;
         double doubleVal = 9.0;

         for (T obj2 : collection) {
            double doubleVal2 = Locations.distanceSquared((Location)function.apply(obj2), location);
            if (doubleVal2 < doubleVal) {
               obj = obj2;
               doubleVal = doubleVal2;
            }
         }

         if (obj != null) {
            return (T)obj;
         }
      }

      return null;
   }
}
