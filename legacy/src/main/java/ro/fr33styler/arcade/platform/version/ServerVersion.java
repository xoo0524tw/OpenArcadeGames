package ro.fr33styler.arcade.platform.version;

import org.bukkit.Bukkit;

public class ServerVersion {
   public static final String a = a();
   public static final int b = b();
   public static final boolean c = c();

   private static String a() {
      String var0 = Bukkit.getServer().getBukkitVersion();
      return var0.length() > 14
         ? var0.substring(0, Bukkit.getServer().getBukkitVersion().length() - 14)
         : var0.substring(0, Bukkit.getServer().getBukkitVersion().length() - 5);
   }

   private static int b() {
      String[] var0 = a.split("\\.");
      return Integer.parseInt(var0[0].equals("1") ? var0[1] : var0[0]);
   }

   private static boolean c() {
      try {
         Class.forName("com.destroystokyo.paper.ParticleBuilder");
         return true;
      } catch (ClassNotFoundException var1) {
         return false;
      }
   }
}
