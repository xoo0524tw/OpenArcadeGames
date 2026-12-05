package ro.fr33styler.arcade.platform.version;

import org.bukkit.Bukkit;

public class ServerVersion {
   public static final String VERSION_STRING = resolveVersionString();
   public static final int MAJOR_VERSION = parseMajorVersion(VERSION_STRING);
   public static final int MINOR_VERSION = parseMinorVersion(VERSION_STRING);
   public static final boolean IS_PAPER = detectPaper();

   private static String resolveVersionString() {
      String version = Bukkit.getServer().getBukkitVersion();
      return version.length() > 14
         ? version.substring(0, version.length() - 14)
         : version.substring(0, version.length() - 5);
   }

   public static int parseMajorVersion(String version) {
      String[] parts = version.split("\\.");
      return Integer.parseInt(parts[0].equals("1") ? parts[1] : parts[0]);
   }

   public static int parseMinorVersion(String version) {
      String[] parts = version.split("\\.");
      return parts[0].equals("1") ? 0 : Integer.parseInt(parts[1]);
   }

   private static boolean detectPaper() {
      try {
         Class.forName("com.destroystokyo.paper.ParticleBuilder");
         return true;
      } catch (ClassNotFoundException ex) {
         return false;
      }
   }
}
