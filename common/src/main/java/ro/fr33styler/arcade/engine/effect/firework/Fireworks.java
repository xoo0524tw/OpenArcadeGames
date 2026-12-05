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
   private static final FireworkEffect[] DEFAULT_EFFECTS = new FireworkEffect[3];
   private static final Type[] DEFAULT_TYPES = new Type[]{Type.BURST, Type.BALL, Type.BALL_LARGE};

   public static Firework spawnRandom(Location location) {
      return spawn(location, (FireworkEffect)Randoms.pickRandom(DEFAULT_EFFECTS));
   }

   public static void detonateRandom(Location location) {
      VersionAdapters.get().detonateFirework(null, spawnRandom(location));
   }

   public static void detonateRandom(ServerPlatform serverPlatform, Location location) {
      VersionAdapters.get().detonateFirework(serverPlatform, spawnRandom(location));
   }

   public static Firework spawnColored(Location location, Color color) {
      return spawn(location, (Type)Randoms.pickRandom(DEFAULT_TYPES), new Color[]{color});
   }

   public static void detonateColored(ServerPlatform serverPlatform, Location location, Color color) {
      VersionAdapters.get().detonateFirework(serverPlatform, spawnColored(location, color));
   }

   public static Firework spawnWithColor(Location location, Color color) {
      return spawn(location, (Type)Randoms.pickRandom(DEFAULT_TYPES), color);
   }

   public static Firework spawn(Location location, Type type, Color... colors) {
      return spawn(location, FireworkEffect.builder().withColor(colors).with(type).build());
   }

   public static Firework spawn(Location location, FireworkEffect fireworkEffect) {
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

      for (int var1 = 0; var1 < DEFAULT_TYPES.length; var1++) {
         DEFAULT_EFFECTS[var1] = var0.with(DEFAULT_TYPES[var1]).build();
      }
   }
}
