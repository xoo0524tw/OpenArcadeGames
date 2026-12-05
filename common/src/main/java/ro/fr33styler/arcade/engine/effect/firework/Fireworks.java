package ro.fr33styler.arcade.engine.effect.firework;

import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.support.random.Randoms;

import org.apache.commons.lang.Validate;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.FireworkEffect.Builder;
import org.bukkit.FireworkEffect.Type;
import org.bukkit.entity.Firework;
import org.bukkit.inventory.meta.FireworkMeta;

public final class Fireworks {
   private static final FireworkEffect[] a = new FireworkEffect[3];
   private static final Type[] b = new Type[]{Type.BURST, Type.BALL, Type.BALL_LARGE};

   public static Firework a(Location location) {
      return a(location, (FireworkEffect)Randoms.a(a));
   }

   public static void b(Location location) {
      VersionAdapters.get().detonateFirework(null, a(location));
   }

   public static void a(ServerPlatform serverPlatform, Location location) {
      VersionAdapters.get().detonateFirework(serverPlatform, a(location));
   }

   public static Firework a(Location location, Color color) {
      return a(location, (Type)Randoms.a(b), new Color[]{color});
   }

   public static void a(ServerPlatform serverPlatform, Location location, Color color) {
      VersionAdapters.get().detonateFirework(serverPlatform, a(location, color));
   }

   public static Firework b(Location location, Color color) {
      return a(location, (Type)Randoms.a(b), color);
   }

   public static Firework a(Location location, Type type, Color... colors) {
      return a(location, FireworkEffect.builder().withColor(colors).with(type).build());
   }

   public static Firework a(Location location, FireworkEffect fireworkEffect) {
      Validate.notNull(location.getWorld(), "The world cannot be null!");
      Firework firework = (Firework)location.getWorld().spawn(location, Firework.class);
      FireworkMeta fireworkMeta = firework.getFireworkMeta();
      fireworkMeta.addEffect(fireworkEffect);
      firework.setFireworkMeta(fireworkMeta);
      return firework;
   }

   static {
      Builder var0 = FireworkEffect.builder();
      var0.withColor(new Color[]{Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.PURPLE});

      for (int var1 = 0; var1 < b.length; var1++) {
         a[var1] = var0.with(b[var1]).build();
      }
   }
}
