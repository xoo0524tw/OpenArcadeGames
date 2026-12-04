package ro.fr33styler.arcade.engine.display.viewer;

import ro.fr33styler.arcade.engine.world.location.Locations;

import java.util.Collection;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class ViewDistance {
   public static <T> T a(Location var0, Collection<T> var1, Function<T, Location> var2) {
      Vector var3 = var0.getDirection();

      for (int var4 = 0; var4 < 20; var4++) {
         var0.add(var3);
         T var5 = null;
         double var6 = 9.0;

         for (T var9 : var1) {
            double var10 = Locations.b((Location)var2.apply(var9), var0);
            if (var10 < var6) {
               var5 = var9;
               var6 = var10;
            }
         }

         if (var5 != null) {
            return (T)var5;
         }
      }

      return null;
   }
}
