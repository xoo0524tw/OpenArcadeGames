package ro.fr33styler.arcade.engine.storage.database;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;
import ro.fr33styler.arcade.engine.storage.database.config.MysqlSettings;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.engine.storage.database.sql.SqlDatabase;
import ro.fr33styler.arcade.engine.storage.database.sqlite.SqliteDatabase;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;

import java.io.File;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class DatabaseManager implements Configuration {
   private File a;
   private SqlDatabase b;
   private final DefaultEngine c;
   @Setting("lobby")
   private Location d;
   @Setting("leaderboards")
   private Map<String, Location> e = new HashMap<>();
   @Setting("togglers-data")
   private Map<String, LeaderboardToggleSettings> f = new HashMap<>();

   public DatabaseManager(DefaultEngine var1) {
      this.c = var1;
   }

   public Location a() {
      return this.d;
   }

   public void a(Location var1) {
      this.d = var1;
   }

   public Map<String, Location> b() {
      return this.e;
   }

   public Map<String, LeaderboardToggleSettings> c() {
      return this.f;
   }

   public SqlDatabase d() {
      return this.b;
   }

   public void e() {
      this.a = new File(this.c.getDataFolder(), "database");
      this.c.getConfigManager().tryLoad(this, new File(this.a, "database.yml"));
   }

   public void f() {
      this.c.getConfigManager().trySave(this, new File(this.a, "database.yml"));
   }

   public void g() {
      if (VendorMarkerProbe.a(this.c.getPlugin()) && UserNonceMarkerProbe.a(this.c.getPlugin())) {
         this.e();
         this.h();
         this.j();
      }

      this.m();
   }

   public void h() {
      for (Entry var2 : this.b().entrySet()) {
         this.c.h().a((String)var2.getKey(), (Location)var2.getValue());
      }
   }

   public void i() {
      this.c.h().d();
   }

   public void j() {
      for (Entry var2 : this.c().entrySet()) {
         this.c.h().a((String)var2.getKey(), (LeaderboardToggleSettings)var2.getValue());
      }
   }

   public void k() {
      this.c.h().f();
   }

   private void m() {
      try {
         MysqlSettings var1 = new MysqlSettings();
         this.c.getConfigManager().tryLoad(var1, new File(this.a, "mysql.yml"));
         if (var1.a()) {
            Class.forName("com.mysql.jdbc.Driver");
            this.b = this.a(var1);
         } else {
            File var2 = new File(this.a, "playerdata.db");
            File var3 = new File(this.a, "playerdata.sql");
            if (var3.exists() && !var2.exists()) {
               var3.renameTo(var2);
            }

            Class.forName("org.sqlite.JDBC");
            this.b = new SqliteDatabase(this.c, var2);
         }
      } catch (SQLException | ClassNotFoundException var4) {
         this.c.getLogger().sendError(var4.getMessage());
         Bukkit.getPluginManager().disablePlugin(this.c.getPlugin());
      }
   }

   private MysqlDatabase a(MysqlSettings var1) throws java.sql.SQLException {
      Properties var2 = new Properties();
      var2.setProperty("user", var1.e());
      var2.setProperty("password", var1.f());
      var2.putAll(var1.g());
      return new MysqlDatabase(this.c, var1, var2);
   }

   public void l() {
      if (this.b != null) {
         this.b.c();
      }

      this.i();
      this.k();
   }
}
