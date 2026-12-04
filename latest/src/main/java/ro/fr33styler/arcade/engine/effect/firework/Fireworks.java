package ro.fr33styler.arcade.engine.effect.firework;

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

   public static Firework a(Location var0) {
      return a(var0, (FireworkEffect)Randoms.a(a));
   }

   public static void b(Location var0) {
      a(var0).detonate();
   }

   public static void a(Location var0, Color var1) {
      b(var0, var1).detonate();
   }

   public static Firework b(Location var0, Color var1) {
      return a(var0, (Type)Randoms.a(b), var1);
   }

   public static Firework a(Location var0, Type var1, Color... var2) {
      return a(var0, FireworkEffect.builder().withColor(var2).with(var1).build());
   }

   public static Firework a(Location var0, FireworkEffect var1) {
      Validate.notNull(var0.getWorld(), "The world cannot be null!");
      Firework var2 = (Firework)var0.getWorld().spawn(var0, Firework.class);
      FireworkMeta var3 = var2.getFireworkMeta();
      var3.addEffect(var1);
      var2.setFireworkMeta(var3);
      return var2;
   }

   static {
      Builder var0 = FireworkEffect.builder();
      var0.withColor(new Color[]{Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.PURPLE});

      for (int var1 = 0; var1 < b.length; var1++) {
         a[var1] = var0.with(b[var1]).build();
      }
   }
}
