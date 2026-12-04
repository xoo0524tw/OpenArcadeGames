package ro.fr33styler.arcade.platform.version;

import org.bukkit.Bukkit;

public class ServerVersion {
   public static final String a = Bukkit.getServer().getBukkitVersion().substring(0, Bukkit.getServer().getBukkitVersion().length() - 14);
   public static final int b = a(a);
   public static final int c = b(a);
   public static final boolean d = a();

   public static int a(String var0) {
      String[] var1 = var0.split("\\.");
      return Integer.parseInt(var1[0].equals("1") ? var1[1] : var1[0]);
   }

   public static int b(String var0) {
      String[] var1 = var0.split("\\.");
      return var1[0].equals("1") ? 0 : Integer.parseInt(var1[1]);
   }

   private static boolean a() {
      try {
         Class.forName("com.destroystokyo.paper.ParticleBuilder");
         return true;
      } catch (ClassNotFoundException var1) {
         return false;
      }
   }
}
