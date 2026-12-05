package ro.fr33styler.arcade.vendor.bstats;

import ro.fr33styler.arcade.vendor.bstats.chart.CustomChart;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.UUID;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class BukkitMetrics {
   private final Plugin plugin;
   private final MetricsBase metricsBase;

   public BukkitMetrics(Plugin plugin2, int index) {
      this.plugin = plugin2;
      File file = new File(plugin2.getDataFolder().getParentFile(), "bStats");
      File file2 = new File(file, "config.yml");
      YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file2);
      if (!yamlConfiguration.isSet("serverUuid")) {
         yamlConfiguration.addDefault("enabled", true);
         yamlConfiguration.addDefault("serverUuid", UUID.randomUUID().toString());
         yamlConfiguration.addDefault("logFailedRequests", false);
         yamlConfiguration.addDefault("logSentData", false);
         yamlConfiguration.addDefault("logResponseStatusText", false);
         yamlConfiguration.options()
            .header(
               "bStats (https://bStats.org) collects some basic information for plugin authors, like how\nmany people use their plugin and their total player count. It's recommended to keep bStats\nenabled, but if you're not comfortable with this, you can turn this setting off. There is no\nperformance penalty associated with having metrics enabled, and data sent to bStats is fully\nanonymous."
            )
            .copyDefaults(true);

         try {
            yamlConfiguration.save(file2);
         } catch (IOException ex) {
         }
      }

      boolean flag = yamlConfiguration.getBoolean("enabled", true);
      String text = yamlConfiguration.getString("serverUuid");
      boolean flag2 = yamlConfiguration.getBoolean("logFailedRequests", false);
      boolean flag3 = yamlConfiguration.getBoolean("logSentData", false);
      boolean flag4 = yamlConfiguration.getBoolean("logResponseStatusText", false);
      boolean flag5 = false;

      try {
         flag5 = Class.forName("io.papermc.paper.threadedregions.RegionizedServer") != null;
      } catch (Exception ex2) {
      }

      this.metricsBase = new MetricsBase(
         "bukkit",
         text,
         index,
         flag,
         this::a,
         this::b,
         flag5 ? null : runnable -> Bukkit.getScheduler().runTask(plugin2, runnable),
         plugin2::isEnabled,
         (text2, throwable) -> this.plugin.getLogger().log(Level.WARNING, text2, throwable),
         text3 -> this.plugin.getLogger().log(Level.INFO, text3),
         flag2,
         flag3,
         flag4,
         false
      );
   }

   public void a(CustomChart customChart) {
      this.metricsBase.a(customChart);
   }

   private void a(JsonObjectBuilder jsonObjectBuilder) {
      jsonObjectBuilder.a("playerAmount", this.a());
      jsonObjectBuilder.a("onlineMode", Bukkit.getOnlineMode() ? 1 : 0);
      jsonObjectBuilder.a("bukkitVersion", Bukkit.getVersion());
      jsonObjectBuilder.a("bukkitName", Bukkit.getName());
      jsonObjectBuilder.a("javaVersion", System.getProperty("java.version"));
      jsonObjectBuilder.a("osName", System.getProperty("os.name"));
      jsonObjectBuilder.a("osArch", System.getProperty("os.arch"));
      jsonObjectBuilder.a("osVersion", System.getProperty("os.version"));
      jsonObjectBuilder.a("coreCount", Runtime.getRuntime().availableProcessors());
   }

   private void b(JsonObjectBuilder jsonObjectBuilder) {
      jsonObjectBuilder.a("pluginVersion", this.plugin.getDescription().getVersion());
   }

   private int a() {
      try {
         Method method = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers");
         return method.getReturnType().equals(Collection.class)
            ? ((Collection)method.invoke(Bukkit.getServer())).size()
            : ((Player[])method.invoke(Bukkit.getServer())).length;
      } catch (Exception ex) {
         return Bukkit.getOnlinePlayers().size();
      }
   }
}
